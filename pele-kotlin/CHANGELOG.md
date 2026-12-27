# Changelog

Releases of the Kotlin port. For what changed in Pele itself, see the [upstream releases](https://github.com/obsidianmd/pele/releases).

## 1.13.0.1 (2026-12-27)

Updates the port from Pele 1.12.0 to 1.13.0:

- Mermaid's palette theme variables set the series colors. Invalid colors are rejected, and labels on a series color contrast with it.
- Quadrant charts use the `quadrantChart` font sizes and wrap point labels at the plot width.
- Block labels rewrap in wider spanning cells.
- An edge into a subgraph no longer pushes its target down a rank.

Backports three fixes from open upstream pull requests (see [BACKPORTS.md](BACKPORTS.md)):

- Unmatched and escaped `*` and `_` in markdown labels are kept as text, as in `_private_var`.
- Flowchart labels and subgraph titles narrow to fit `maxWidth`.
- States with the `internal-link` class emit an anchor and link metadata.

Fixes in the port:

- Flowcharts and ER diagrams with an edge between a subgraph and a node inside it could throw `IndexOutOfBoundsException`. Earlier releases are affected.
- Characters outside the Basic Multilingual Plane, such as emoji, now match upstream in use-case boundary IDs and in the fill of a treemap `valueFormat`.
- Rendering leaves no objects of this library on the calling thread, so a host can unload it.

## 1.12.0.1 (2026-10-29)

- Faster XML escaping and number formatting.
- `LinkInfo`, `MathMarkup`, `ParseLimits`, `ParseOptions` and `Location` are data classes, and a render result's `links` is a read-only `List`.
- Fixes a crash on agentflow diagrams with a tiny `rankSpacing`.

## 1.12.0 (2026-10-29)

First release: all 33 diagram types of Pele 1.12.0.
