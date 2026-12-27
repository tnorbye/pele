// Ported from Pele src/text/icons.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele.text

import pele.IconResolver
import pele.js.ThreadScoped

// The host's icons for the render in progress. A label leaves room for an icon only when the
// host has one by that name, and layout has to know that before anything is drawn.
// PORT: per-thread state, as renders may run concurrently.
private class IconState(val resolver: IconResolver?, val found: MutableMap<String, String>)

private val state = ThreadScoped<IconState>()

fun <T> withIcons(icons: IconResolver?, run: () -> T): T =
  state.with(IconState(icons, HashMap()), run)

fun iconMarkup(name: String): String {
  val s = state.get() ?: return ""
  val resolver = s.resolver ?: return ""
  var markup = s.found[name]
  if (markup == null) {
    markup = resolver(name) ?: ""
    s.found[name] = markup
  }
  return markup
}
