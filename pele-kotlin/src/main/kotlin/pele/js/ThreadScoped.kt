// PORT: JVM-only helper with no upstream counterpart (see UPDATE.md).
package pele.js

/**
 * A module-level `let` that upstream sets for the length of a call. Kept per thread, as renders may
 * run concurrently, and removed after the outermost call: a value left behind would keep this
 * library's class loader alive for as long as the thread.
 */
internal class ThreadScoped<T : Any> {
  private val local = ThreadLocal<T?>()

  fun get(): T? = local.get()

  fun <R> with(value: T, run: () -> R): R {
    val outer = local.get()
    local.set(value)
    try {
      return run()
    } finally {
      if (outer == null) local.remove() else local.set(outer)
    }
  }
}
