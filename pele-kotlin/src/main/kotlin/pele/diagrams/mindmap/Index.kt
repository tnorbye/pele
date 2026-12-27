// Ported from Pele src/diagrams/mindmap/index.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele.diagrams.mindmap

import pele.Config
import pele.Diagram
import pele.ParseLimits
import pele.RenderOptions
import pele.Rendered

val mindmap: Diagram<MindmapModel> =
  object : Diagram<MindmapModel> {
    override val type = "mindmap"
    override val math = true

    override fun parse(
      source: String,
      config: Config,
      title: String?,
      lineOffset: Int,
      limits: ParseLimits,
    ): MindmapModel {
      val db = MindmapDb()
      db.title = title
      parseMindmap(source, db)
      return db
    }

    override fun render(model: MindmapModel, config: Config, options: RenderOptions): Rendered =
      renderMindmap(model, config, options)
  }
