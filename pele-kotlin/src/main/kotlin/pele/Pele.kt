// Ported from Pele src/index.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele

// PORT: index.ts registers every diagram type; Core.kt does so when it is first used. The public
// API (render, parse, detectType, supports, register, registered, PeleError, forgetTextWidths)
// lives in Core.kt and text/Measurer.kt, in package `pele` and `pele.text`.

const val PELE_VERSION = "1.13.0"
const val PELE_UPSTREAM_COMMIT = "3a2f075ee0c3d914f0fad3545fc0f193693975ac"

// PORT: git tree hash of the TypeScript src/ this matches, including the backports in BACKPORTS.md.
const val PELE_SOURCE_TREE = "bcd5a9082e1a25540ff183b122178285cdb4a9e5"
