// PORT: JVM-only helper with no upstream counterpart (see UPDATE.md).
// Generated inputs cannot be recovered by extracting string literals from upstream tests.
export function stressInputs(type) {
  const inputs = [];
  for (const size of [1000, 10000, 40000]) {
    const text = 'a'.repeat(size);
    if (type === 'railroad') inputs.push({ src: `railroad-ebnf-beta\nr = "${text}";`, options: {} });
    if (type === 'pie') {
      inputs.push({ src: `pie\n"${text}": 1`, options: {} });
      inputs.push({ src: `%%{init: {"theme":"${text}"}}%%\npie\n"A": 1`, options: {} });
    }
  }
  if (type === 'journey') {
    for (const count of [500, 1000, 3000]) {
      const src = 'journey\nsection A\n' + 'Task: 5: A\n'.repeat(count);
      inputs.push({ src, options: {} }, { src, options: { maxWidth: 320 } });
    }
  }
  if (type === 'flowchart') {
    // PR #135 builds these labels dynamically, so literal extraction misses them.
    for (const label of ['_private_var', 'a *b * c', '_id and _name_', '\\*not\\*', '*a \\* b', 'a \\\\ b *c*', '*foo**bar*',
      'a*b*c', 'a_b_c', '**bold**text', '__init__', 'x **y', 'see *note', 'This **is** _Markdown_']) {
      inputs.push({ src: `flowchart LR\n A["\`${label}\`"]`, options: {} });
    }
    // PR #144's width budget and direction are part of the regression.
    const down = 'flowchart TD\n A[Agent writes the page] --> B[Browser draws the widgets and the page]\n A --> C[Agent fixes the markup and tries again]';
    const grouped = 'flowchart TD\n subgraph S[The operations that prepare and validate every incoming request]\n A --> B\n end';
    for (const src of [down, grouped, down.replace('flowchart TD', 'flowchart LR')]) {
      inputs.push({ src, options: {} }, { src, options: { maxWidth: 342 } });
    }
  }
  return inputs;
}
