// Ported from Pele src/diagrams/quadrant/index.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele.diagrams.quadrant

import pele.Config
import pele.Diagram
import pele.ParseLimits
import pele.RenderOptions
import pele.Rendered

val quadrantChart: Diagram<QuadrantDb> =
  object : Diagram<QuadrantDb> {
    override val type = "quadrantChart"

    override fun parse(
      source: String,
      config: Config,
      title: String?,
      lineOffset: Int,
      limits: ParseLimits,
    ): QuadrantDb {
      val db = QuadrantDb()
      db.title = title
      parseQuadrant(source, db)
      return db
    }

    override fun render(model: QuadrantDb, config: Config, options: RenderOptions): Rendered =
      renderQuadrant(model, config, options)
  }
