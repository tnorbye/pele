// PORT: JVM-only helper with no upstream counterpart (see UPDATE.md).
package pele

import java.io.File
import java.lang.ref.WeakReference
import java.net.URLClassLoader
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertNull

// Runs in its own class loader, so it may only be used through Runnable.
class RenderEveryType : Runnable {
  override fun run() {
    for (type in Goldens.types()) {
      for (record in Goldens.load(type).take(20)) {
        check(Goldens.check(record) == null) { "$record" }
      }
    }
  }
}

class ThreadStateTest {
  // A host that unloads the port can't free its classes while a live thread refers to them.
  @Test
  fun rendersLeaveNothingOnTheThreadThatPinsTheClassLoader() {
    val thread = Executors.newSingleThreadExecutor()
    try {
      val loader = renderInOwnLoader { thread.submit(it).get() }
      for (i in 0 until 50) {
        if (loader.get() == null) break
        System.gc()
        Thread.sleep(20)
      }
      assertNull(loader.get(), "the thread still refers to the port's classes")
    } finally {
      thread.shutdown()
      thread.awaitTermination(10, TimeUnit.SECONDS)
    }
  }

  private fun renderInOwnLoader(run: (Runnable) -> Unit): WeakReference<ClassLoader> {
    val classPath =
      System.getProperty("java.class.path").split(File.pathSeparator).map {
        File(it).toURI().toURL()
      }
    val loader = URLClassLoader(classPath.toTypedArray(), ClassLoader.getPlatformClassLoader())
    val probe = loader.loadClass("pele.RenderEveryType").getDeclaredConstructor().newInstance()
    check(probe.javaClass.classLoader === loader)
    run(probe as Runnable)
    loader.close()
    return WeakReference(loader)
  }
}
