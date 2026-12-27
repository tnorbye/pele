// Ported from Pele src/svg/palette.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele.svg

import pele.Config
import pele.isRecord
import pele.js.JsRegExp
import pele.js.jsMatchAll
import pele.js.jsSlice
import pele.js.jsTrim

// Mermaid's palette theme variables, which set a diagram's own series colors. `first` is the
// number of the variable for the first series. Mindmap branches start at cScale1, as cScale0
// is the root's in Mermaid's styles. A venn palette repeats the colors it sets, as in Mermaid.
private class PaletteSpec(val prefix: String, val first: Int, val repeat: Boolean = false)

private val PALETTES =
  mapOf(
    "pie" to PaletteSpec("pie", 1),
    "gitGraph" to PaletteSpec("git", 0),
    "timeline" to PaletteSpec("cScale", 0),
    "radar" to PaletteSpec("cScale", 0),
    "treemap" to PaletteSpec("cScale", 0),
    "mindmap" to PaletteSpec("cScale", 1),
    "venn" to PaletteSpec("venn", 1, true),
  )
private const val SLOTS = 8
private val RE_CHARS = JsRegExp("""^[\w\s#%.,+\-/()]{1,200}$""")
private val RE_FUNCTION = JsRegExp("""([\w-]*)\s*\(""", "g")
private val RE_VAR = JsRegExp("""var\(\s*([\w-]*)""", "gi")
private val FUNCTIONS =
  setOf(
    "rgb",
    "rgba",
    "hsl",
    "hsla",
    "hwb",
    "lab",
    "lch",
    "oklab",
    "oklch",
    "color",
    "color-mix",
    "light-dark",
    "var",
  )

@Suppress("UNCHECKED_CAST")
private fun record(value: Any?): Config = if (isRecord(value)) value as Config else linkedMapOf()

// A color that can't load a resource, end its declaration or read the page's own variables.
// Values outside functions are checked as colors, so a typo keeps the theme color.
private fun safeColor(value: Any?): String? {
  if (value !is String) return null
  val color = value.jsTrim()
  if (!RE_CHARS.test(color)) return null
  if (!color.contains('(')) return if (plainColor(color)) color else null
  var depth = 0
  for (char in color) {
    if (char == '(') depth++
    else if (char == ')') {
      depth--
      if (depth < 0) return null
    }
  }
  if (depth != 0) return null
  for (match in color.jsMatchAll(RE_FUNCTION)) {
    if (match[1]!!.lowercase() !in FUNCTIONS) return null
  }
  for (match in color.jsMatchAll(RE_VAR)) {
    if (!match[1]!!.startsWith("--pele-")) return null
  }
  return color
}

// Splits at the commas between colors, not those inside rgb() and other functions.
private fun splitList(value: String): List<String> {
  val parts = ArrayList<String>()
  var depth = 0
  var start = 0
  for (i in value.indices) {
    val char = value[i]
    if (char == '(') depth++
    else if (char == ')') depth--
    else if (char == ',' && depth == 0) {
      parts.add(value.jsSlice(start, i))
      start = i + 1
    }
  }
  parts.add(value.jsSlice(start))
  return parts.map { it.jsTrim() }
}

private class Entries(val list: List<Any?>, val repeat: Boolean)

private fun entries(type: String, vars: Config): Entries? {
  if (type == "xychart") {
    val list = record(vars["xyChart"])["plotColorPalette"]
    return if (list is String) Entries(splitList(list), true) else null
  }
  val palette = PALETTES[type] ?: return null
  var list: List<Any?> = (0 until SLOTS).map { vars[palette.prefix + (palette.first + it)] }
  if (palette.repeat) list = list.filter { it != null && it != "" }
  return Entries(list, palette.repeat)
}

class Palette(val style: String, val inks: List<String?>)

private val NONE = Palette("", emptyList())

// The --pele-series-* declarations for the palette a diagram's theme variables set. An entry
// that isn't a usable color leaves its series in the theme's color.
fun palette(type: String, config: Config): Palette {
  val found = entries(type, record(config["themeVariables"])) ?: return NONE
  if (found.list.isEmpty()) return NONE
  val list = found.list
  val repeat = found.repeat
  val style = StringBuilder()
  val inks = MutableList<String?>(SLOTS) { null }
  for (i in 0 until SLOTS) {
    if (!repeat && i >= list.size) break
    val color = safeColor(list[i % list.size]) ?: continue
    style.append(";--pele-series-${i + 1}:$color")
    inks[i] = ink(";fill:$color")
  }
  return if (style.isEmpty()) NONE else Palette(esc(style.toString()), inks)
}

// PORT: isolate dynamic palette scope between concurrent renders, preserving nested calls.
private val current = ThreadLocal.withInitial { NONE }

fun <T> withPalette(next: Palette, run: () -> T): T {
  val outer = current.get()
  current.set(next)
  try {
    return run()
  } finally {
    current.set(outer)
  }
}

fun paletteStyle(): String = current.get().style

// A fill for a label on the series color, when the palette sets one that needs it.
fun seriesInkFill(index: Int): String {
  val color = current.get().inks.getOrNull(((index % SLOTS) + SLOTS) % SLOTS)
  return if (!color.isNullOrEmpty()) " fill=\"$color\"" else ""
}
