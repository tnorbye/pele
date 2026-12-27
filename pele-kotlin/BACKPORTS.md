# Backports in 1.13.0.1

Base: upstream Pele 1.13.0, `3a2f075ee0c3d914f0fad3545fc0f193693975ac`.
TypeScript oracle: this fork's `src/`, git tree `bcd5a9082e1a25540ff183b122178285cdb4a9e5`.

These PRs were open when selected on 2026-12-27. Their patches were applied to TypeScript
and ported to Kotlin; they are not part of upstream 1.13.0.

| PR | Exact reviewed head | Behavior |
|---|---|---|
| [#135](https://github.com/obsidianmd/pele/pull/135) | `f2cd43107f60eb4ac5b15b3106a61c6e70e3c95e` | Preserve unmatched and escaped markdown emphasis markers. |
| [#144](https://github.com/obsidianmd/pele/pull/144) | `ae3a7b343136dfc8ae0cfcee586e7294715ff556` | Narrow flowchart labels and subgraph titles under `maxWidth`. |
| [#143](https://github.com/obsidianmd/pele/pull/143) | `cb8f1f5043e24d843caa6dba6d30cedf3e051cee` | Emit anchors and link metadata for state name labels marked `internal-link`. |

`PELE_UPSTREAM_COMMIT` and `PELE_VERSION` identify the upstream release. `PELE_SOURCE_TREE`
is the git tree hash of the exact `src/` used for parity checks, including these backports
(`git rev-parse <commit>:src`). It depends only on the files, so it survives squashing and rebasing.
The three changed Kotlin files have an `Includes backports` line in their headers.

On the next upstream update, compare against `PELE_SOURCE_TREE` and check which fixes landed.
Retire entries incorporated upstream; explicitly reapply any still needed, pin the resulting
TypeScript source tree, and regenerate the goldens. Do not assume a newer release includes
an unmerged PR.
