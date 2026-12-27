// Ported from Pele src/diagrams/treemap/index.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele.diagrams.treemap

import pele.Config
import pele.Diagram
import pele.ParseLimits
import pele.RenderOptions
import pele.Rendered

val treemap: Diagram<TreemapModel> =
  object : Diagram<TreemapModel> {
    override val type = "treemap"

    override fun parse(
      source: String,
      config: Config,
      title: String?,
      lineOffset: Int,
      limits: ParseLimits,
    ): TreemapModel = buildTreemap(parseTreemap(source), title)

    override fun render(model: TreemapModel, config: Config, options: RenderOptions): Rendered =
      renderTreemap(model, config, options)
  }
