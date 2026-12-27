// Ported from Pele src/diagrams/ishikawa/types.ts @ 3a2f075ee0c3d914f0fad3545fc0f193693975ac
// Copyright (c) 2026 kepano, MIT License.
package pele.diagrams.ishikawa

class IshikawaNode(
  val text: String,
  val children: MutableList<IshikawaNode>,
)

// The root is the effect; its children are the categories of causes, theirs the causes, and so on.
interface IshikawaModel {
  val type: String
  val title: String?
  val root: IshikawaNode?
}
