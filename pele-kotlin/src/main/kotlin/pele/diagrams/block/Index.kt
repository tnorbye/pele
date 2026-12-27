// Ported from Pele src/diagrams/block/index.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele.diagrams.block

import pele.Config
import pele.Diagram
import pele.ParseLimits
import pele.RenderOptions
import pele.Rendered

val block: Diagram<BlockDb> =
  object : Diagram<BlockDb> {
    override val type = "block"
    override val math = true

    override fun parse(
      source: String,
      config: Config,
      title: String?,
      lineOffset: Int,
      limits: ParseLimits,
    ): BlockDb {
      val db = BlockDb()
      db.title = title
      parseBlock(source, db)
      return db
    }

    override fun render(model: BlockDb, config: Config, options: RenderOptions): Rendered =
      renderBlock(model, config, options)
  }
