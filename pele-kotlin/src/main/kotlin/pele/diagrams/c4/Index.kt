// Ported from Pele src/diagrams/c4/index.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele.diagrams.c4

import pele.Config
import pele.Diagram
import pele.ParseLimits
import pele.RenderOptions
import pele.Rendered

val c4: Diagram<C4Db> =
  object : Diagram<C4Db> {
    override val type = "c4"

    override fun parse(
      source: String,
      config: Config,
      title: String?,
      lineOffset: Int,
      limits: ParseLimits,
    ): C4Db {
      val db = C4Db()
      if (!title.isNullOrEmpty()) db.setTitle(title)
      parseC4(source, db)
      return db
    }

    override fun render(model: C4Db, config: Config, options: RenderOptions): Rendered =
      renderC4(model, config, options)
  }
