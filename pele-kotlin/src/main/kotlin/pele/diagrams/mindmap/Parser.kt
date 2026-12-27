// Ported from Pele src/diagrams/mindmap/parser.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele.diagrams.mindmap

import pele.diagrams.common.OutlineDb
import pele.diagrams.common.ScanTokens
import pele.diagrams.common.parseOutline
import pele.diagrams.common.tokenize as tokenizeOutline

fun tokenize(src: String): ScanTokens = tokenizeOutline(src, false)

fun parseMindmap(src: String, db: OutlineDb) {
  parseOutline(src, db, false)
}
