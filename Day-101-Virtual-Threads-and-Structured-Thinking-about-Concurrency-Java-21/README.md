# Day 101 · Virtual Threads and Structured Thinking about Concurrency (Java 21)

_Multithreading and Concurrency_

## Virtual threads (Project Loom, Java 21)
Classic **platform threads** map 1:1 to OS threads (~1 MB stack each) → a few thousand at most. **Virtual threads** are lightweight threads managed by the JVM; millions can exist. When a virtual thread blocks (sleep, I/O, waiting on a socket), the JVM **unmounts** it and the carrier OS thread runs another one.
```java
Thread.ofVirtual().start(() -> handle(request));
Thread.startVirtualThread(task);
try (var ex = Executors.newVirtualThreadPerTaskExecutor()) { ex.submit(task); }
```
- Best for **I/O-bound** work with many concurrent tasks (servers, calling many APIs).
- No benefit for CPU-bound work (cores are the limit).
- Don't pool virtual threads; create one per task.
- Avoid long blocking inside `synchronized` (it *pins* the carrier thread in Java 21; use ReentrantLock).

## Concurrency checklist
1. Prefer immutable objects and confinement (data owned by one thread).
2. Use high-level tools: executors, concurrent collections, CompletableFuture.
3. Keep critical sections short; never call unknown code while holding a lock.
4. Always handle `InterruptedException` (restore the flag with `Thread.currentThread().interrupt()`).
5. Test with many threads and repeated runs; races hide.

## Examples

### Example 1: 10,000 blocking tasks: virtual threads vs a small platform pool  ([`Example1.java`](Example1.java))

```java
import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Example1 {
    static long run(ExecutorService ex, int tasks, AtomicInteger done) {
        long t0 = System.nanoTime();
        try (ex) {
            for (int i = 0; i < tasks; i++)
                ex.submit(() -> {
                    try { Thread.sleep(Duration.ofMillis(100)); } catch (InterruptedException e) { return; }   // simulated I/O wait
                    done.incrementAndGet();
                });
        }                                                       // waits for all tasks
        return (System.nanoTime() - t0) / 1_000_000;
    }

    public static void main(String[] args) {
        AtomicInteger d1 = new AtomicInteger(), d2 = new AtomicInteger();
        long virtualMs = run(Executors.newVirtualThreadPerTaskExecutor(), 10_000, d1);
        long platformMs = run(Executors.newFixedThreadPool(100), 1_000, d2);
        System.out.println("virtual : 10,000 tasks of 100 ms finished, all done = " + (d1.get() == 10_000) + ", took under 3 s = " + (virtualMs < 3000));
        System.out.println("platform: only 1,000 tasks with 100 threads, all done = " + (d2.get() == 1_000) + " (needs about 1 s: 10 rounds of 100 ms)");
        System.out.println("10,000 tasks on 100 platform threads would need about 10 s");
    }
}
```

### Example 2: Creating virtual threads directly and checking their properties  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    public static void main(String[] args) throws InterruptedException {
        Thread v = Thread.ofVirtual().name("meter-reader-", 1).start(() ->
            System.out.println("virtual? " + Thread.currentThread().isVirtual() + ", name " + Thread.currentThread().getName()));
        v.join();
        Thread p = Thread.ofPlatform().name("classic").start(() ->
            System.out.println("virtual? " + Thread.currentThread().isVirtual() + ", name " + Thread.currentThread().getName()));
        p.join();

        List<Thread> threads = new ArrayList<>();
        int[] results = new int[100_000];
        for (int i = 0; i < results.length; i++) {
            final int id = i;
            threads.add(Thread.startVirtualThread(() -> results[id] = id % 10));
        }
        for (Thread t : threads) t.join();
        long sum = 0;
        for (int r : results) sum += r;
        System.out.println("100,000 virtual threads started and joined, sum of results = " + sum);
        System.out.println("virtual threads are always daemon: " + v.isDaemon());
    }
}
```

### Example 3: A concurrent web-crawler simulation with virtual threads and a ConcurrentHashMap  ([`Example3.java`](Example3.java))

```java
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Phaser;

public class Example3 {
    static final Map<String, List<String>> site = Map.of(
        "/", List.of("/courses", "/about", "/blog"),
        "/courses", List.of("/courses/java", "/courses/python", "/"),
        "/courses/java", List.of("/courses/java/streams", "/courses/java/threads"),
        "/courses/python", List.of("/courses"),
        "/blog", List.of("/blog/post-1", "/blog/post-2"),
        "/blog/post-1", List.of("/courses/java"));

    public static void main(String[] args) {
        Set<String> visited = ConcurrentHashMap.newKeySet();
        Phaser pending = new Phaser(1);                      // counts tasks still running
        try (ExecutorService ex = Executors.newVirtualThreadPerTaskExecutor()) {
            crawl("/", visited, pending, ex);
            pending.arriveAndAwaitAdvance();                 // wait until every crawl task has finished
        }
        System.out.println("visited " + visited.size() + " pages:");
        visited.stream().sorted().forEach(p -> System.out.println("  " + p));
    }

    static void crawl(String page, Set<String> visited, Phaser pending, ExecutorService ex) {
        if (!visited.add(page)) return;                      // atomic "check and add"
        pending.register();
        ex.submit(() -> {
            try {
                Thread.sleep(30);                            // pretend to download the page
                for (String link : site.getOrDefault(page, List.of())) crawl(link, visited, pending, ex);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                pending.arriveAndDeregister();
            }
        });
    }
}
```

## Practice

1. Simulate 50,000 HTTP calls of 200 ms each with virtual threads and measure the time.
2. Compare a CPU-heavy task on virtual threads and on a fixed pool — which is faster? Why?
3. Rewrite the producer-consumer example with virtual threads.
4. What does "pinning" a virtual thread mean?

---

[⬅ Day 100](../Day-100-CompletableFuture-Asynchronous-Pipelines/README.md) · [🏠 Home](../README.md) · [Day 102 ➡](../Day-102-Annotations-Built-in-and-Custom/README.md)
