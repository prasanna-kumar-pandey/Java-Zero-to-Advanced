# Day 104 · JVM Internals: Class Loading, Memory Areas and Garbage Collection

_Advanced Java_

## From .java to running code
`javac` → bytecode (`.class`) → **class loader** loads it → **bytecode verifier** checks it → **interpreter** runs it → the **JIT compiler** (C1, C2) compiles hot methods to native code.

## Class loaders (delegation: ask the parent first)
**Bootstrap** (java.base, JDK core) → **Platform** (other JDK modules) → **Application/System** (your classpath). Custom loaders power plugins and app servers.

## Memory areas
| Area | Holds | Shared? |
|------|-------|---------|
| **Heap** | all objects and arrays (young gen: Eden + survivors, old gen) | yes |
| **Stack** (per thread) | frames: local variables, parameters, return addresses | no |
| **Metaspace** | class metadata, method code | yes |
| PC register, native stack | per thread | no |

Errors: `StackOverflowError` (deep recursion), `OutOfMemoryError: Java heap space` (too many live objects), `OutOfMemoryError: Metaspace` (too many classes).

## Garbage collection
Objects that are **unreachable** from GC roots (stack variables, static fields, active threads) are collected. Most objects die young → **generational** collectors. Collectors: Serial, Parallel, **G1** (default), **ZGC** and Shenandoah (very low pauses). Tune with `-Xms`, `-Xmx`, `-XX:+UseZGC`; observe with `jcmd`, `jstat`, VisualVM, JFR.

## Reference types
Strong (normal) → **Soft** (cleared when memory is low: caches) → **Weak** (cleared at the next GC: `WeakHashMap`) → **Phantom** (cleanup tracking, `Cleaner`). `finalize()` is deprecated — use try-with-resources or `Cleaner`.

## Examples

### Example 1: Class loaders and when classes are loaded  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static class Lazy {
        static { System.out.println("  Lazy class initialised now (first real use)"); }
        static int value() { return 42; }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("String loaded by: " + String.class.getClassLoader() + " (null = bootstrap loader)");
        System.out.println("java.sql.Date loaded by: " + java.sql.Date.class.getClassLoader().getName());
        System.out.println("this class loaded by: " + Example1.class.getClassLoader().getName());
        System.out.println("its parent: " + Example1.class.getClassLoader().getParent().getName());

        System.out.println("declaring a variable of type Lazy...");
        Lazy unused = null;
        System.out.println("variable declared (" + unused + "), class not initialised yet");
        System.out.println("calling Lazy.value() = " + Lazy.value());
        Class<?> c = Class.forName("java.util.concurrent.ConcurrentHashMap");
        System.out.println("Class.forName loaded " + c.getSimpleName() + " from module " + c.getModule().getName());
    }
}
```

### Example 2: Stack vs heap, reachability and weak references  ([`Example2.java`](Example2.java))

```java
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

public class Example2 {
    static int depth = 0;
    static void recurse() { depth++; recurse(); }

    public static void main(String[] args) throws InterruptedException {
        int localPrimitive = 5;                     // lives in main's stack frame
        int[] heapArray = new int[1000];            // reference on the stack, array on the heap
        heapArray[0] = localPrimitive;

        try { recurse(); } catch (StackOverflowError e) { System.out.println("stack depth reached about " + (depth / 1000) * 1000 + " frames"); }

        byte[] big = new byte[10_000_000];
        WeakReference<byte[]> weak = new WeakReference<>(big);
        System.out.println("weak ref before GC: " + (weak.get() != null));
        big = null;                                 // no strong reference left -> unreachable
        for (int i = 0; i < 5 && weak.get() != null; i++) { System.gc(); Thread.sleep(20); }
        System.out.println("weak ref after GC : " + (weak.get() != null ? "still there (GC is only a hint)" : "cleared"));

        Map<Object, String> cache = new WeakHashMap<>();
        Object key = new Object();
        cache.put(key, "session data");
        key = null;
        for (int i = 0; i < 5 && !cache.isEmpty(); i++) { System.gc(); Thread.sleep(20); }
        System.out.println("WeakHashMap entry removed after its key became unreachable: " + cache.isEmpty() + ", array[0] = " + heapArray[0]);
    }
}
```

### Example 3: Watching the heap and garbage collectors with the management API  ([`Example3.java`](Example3.java))

```java
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.util.ArrayList;
import java.util.List;

public class Example3 {
    public static void main(String[] args) {
        MemoryMXBean mem = ManagementFactory.getMemoryMXBean();
        MemoryUsage before = mem.getHeapMemoryUsage();
        List<double[]> garbage = new ArrayList<>();
        for (int round = 0; round < 200; round++) {
            garbage.add(new double[50_000]);                 // ~400 KB each
            if (garbage.size() > 20) garbage.remove(0);       // older ones become garbage
        }
        MemoryUsage after = mem.getHeapMemoryUsage();
        System.out.println("heap used grew while allocating: " + (after.getUsed() != before.getUsed()) + ", max heap set: " + (after.getMax() > 0));
        long collections = 0;
        for (GarbageCollectorMXBean gc : ManagementFactory.getGarbageCollectorMXBeans()) {
            System.out.println("collector: " + gc.getName());
            collections += gc.getCollectionCount();
        }
        System.out.println("garbage collections happened: " + (collections > 0) + ", live arrays kept " + garbage.size());
        System.out.println("JVM flags you can try: -Xmx256m -XX:+UseG1GC -Xlog:gc");
    }
}
```

## Practice

1. Run a program with `-Xlog:gc` and read the GC log lines.
2. Create a memory leak with a static list that keeps growing, then fix it.
3. Use `jcmd <pid> GC.heap_info` or VisualVM on a running program.
4. Explain young and old generations in two sentences.

---

[⬅ Day 103](../Day-103-Reflection-Inspecting-and-Using-Classes-at-Run-Time/README.md) · [🏠 Home](../README.md) · [Day 105 ➡](../Day-105-The-Java-Platform-Module-System-JPMS/README.md)
