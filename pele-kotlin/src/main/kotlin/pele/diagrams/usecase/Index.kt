// Ported from Pele src/diagrams/usecase/index.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele.diagrams.usecase

import pele.Config
import pele.Diagram
import pele.ParseLimits
import pele.RenderOptions
import pele.Rendered

val usecase: Diagram<UsecaseModel> =
  object : Diagram<UsecaseModel> {
    override val type = "usecase"
    override val math = true

    override fun parse(
      source: String,
      config: Config,
      title: String?,
      lineOffset: Int,
      limits: ParseLimits,
    ): UsecaseModel = parseUsecase(source, title)

    override fun render(model: UsecaseModel, config: Config, options: RenderOptions): Rendered =
      renderUsecase(model, config, options)
  }
