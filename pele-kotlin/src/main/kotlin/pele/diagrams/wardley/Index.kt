// Ported from Pele src/diagrams/wardley/index.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele.diagrams.wardley

import pele.Config
import pele.Diagram
import pele.ParseLimits
import pele.RenderOptions
import pele.Rendered

val wardley: Diagram<WardleyModel> =
  object : Diagram<WardleyModel> {
    override val type = "wardley"
    override val section: String? = "wardley-beta"

    override fun parse(
      source: String,
      config: Config,
      title: String?,
      lineOffset: Int,
      limits: ParseLimits,
    ): WardleyModel = buildWardley(parseWardley(source), title)

    override fun render(model: WardleyModel, config: Config, options: RenderOptions): Rendered =
      renderWardley(model, config, options)
  }
