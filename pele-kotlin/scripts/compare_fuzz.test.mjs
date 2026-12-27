// PORT: JVM-only helper with no upstream counterpart (see UPDATE.md).
import { strict as assert } from 'node:assert';
import { spawnSync } from 'node:child_process';
import { mkdtempSync, readFileSync, rmSync, symlinkSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { test } from 'node:test';
import { fileURLToPath } from 'node:url';
import { compare } from './compare_fuzz.mjs';

test('compares every record, including missing and empty output', () => {
  assert.equal(compare('OK a\nOK b\n', 'OK a\nOK b\n').differences, 0);
  assert.equal(compare('OK a\nOK b\n', 'OK a\nERR b\n').differences, 1);
  assert.equal(compare('OK a\nOK b\n', 'OK a\n').differences, 1);
  assert.equal(compare('OK a\n', 'OK a\nOK b\n').differences, 1);
  assert.equal(compare('', '').differences, 1);
  assert.equal(compare('\n', '\n').differences, 1);
});

test('reports differences when run through a symlink', () => {
  const dir = mkdtempSync(join(tmpdir(), 'pele-compare-'));
  try {
    const at = (name) => join(dir, name);
    symlinkSync(fileURLToPath(new URL('.', import.meta.url)), at('scripts'));
    writeFileSync(at('up.txt'), 'OK a\n');
    writeFileSync(at('kt.txt'), 'OK b\n');
    const { status } = spawnSync(process.execPath, [at('scripts/compare_fuzz.mjs'), at('up.txt'), at('kt.txt'), at('report.txt')]);
    assert.equal(status, 1);
    assert.match(readFileSync(at('report.txt'), 'utf8'), /1 DIFF/);
  } finally {
    rmSync(dir, { recursive: true });
  }
});
