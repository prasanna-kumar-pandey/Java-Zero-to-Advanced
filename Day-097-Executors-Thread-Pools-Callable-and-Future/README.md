# Day 097 · Executors, Thread Pools, Callable and Future

_Multithreading and Concurrency_

## Don't create threads by hand for every task
Creating threads is expensive; an **ExecutorService** keeps a **pool** of threads and a queue of tasks:
```java
ExecutorService pool = Executors.newFixedThreadPool(4);
pool.submit(() -> work());                       // Runnable
Future<Integer> f = pool.submit(() -> compute()); // Callable<V>: returns a value, may throw
Integer result = f.get();                         // waits for the result
pool.shutdown();                                   // no new tasks; finishes queued ones
pool.awaitTermination(1, TimeUnit.MINUTES);
```
Java 19+: `ExecutorService` is `AutoCloseable` → `try (var pool = Executors.newFixedThreadPool(4)) { ... }`.

## Kinds of pools
| Factory | Use |
|---------|-----|
| `newFixedThreadPool(n)` | CPU work, n ≈ number of cores |
| `newCachedThreadPool()` | many short tasks |
| `newSingleThreadExecutor()` | tasks one after another, in order |
| `newScheduledThreadPool(n)` | delays and periodic tasks |
| `newVirtualThreadPerTaskExecutor()` | (21) huge numbers of blocking tasks |
| `ForkJoinPool` / `newWorkStealingPool` | divide-and-conquer |

## Future
`get()`, `get(timeout, unit)`, `isDone()`, `cancel(true)`. Exceptions thrown inside the task arrive wrapped in an `ExecutionException`. `invokeAll(tasks)` runs a list of Callables; `invokeAny` returns the first successful one.

## Examples

### Example 1: A fixed thread pool with Callable tasks and Futures  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Example1 {
    static long countPrimes(int from, int to) {
        long c = 0;
        outer:
        for (int n = Math.max(2, from); n < to; n++) {
            for (int d = 2; (long) d * d <= n; d++) if (n % d == 0) continue outer;
            c++;
        }
        return c;
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int limit = 2_000_000, chunks = 8;
        try (ExecutorService pool = Executors.newFixedThreadPool(4)) {
            List<Future<Long>> futures = new ArrayList<>();
            for (int i = 0; i < chunks; i++) {
                int from = i * limit / chunks, to = (i + 1) * limit / chunks;
                Callable<Long> task = () -> countPrimes(from, to);
                futures.add(pool.submit(task));
            }
            long total = 0;
            for (int i = 0; i < chunks; i++) {
                long part = futures.get(i).get();             // waits if not finished
                System.out.printf("chunk %d: %,d primes%n", i, part);
                total += part;
            }
            System.out.printf("primes below %,d: %,d%n", limit, total);
        }                                                       // close() = shutdown + wait
    }
}
```

### Example 2: invokeAll, exceptions inside tasks and timeouts  ([`Example2.java`](Example2.java))

```java
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Example2 {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        List<Callable<String>> checks = List.of(
            () -> "feeder-1 OK",
            () -> { throw new IllegalStateException("feeder-2 relay not responding"); },
            () -> { Thread.sleep(50); return "feeder-3 OK"; });
        for (Future<String> f : pool.invokeAll(checks)) {
            try {
                System.out.println(f.get());
            } catch (ExecutionException e) {
                System.out.println("task failed: " + e.getCause().getMessage());   // the real exception is the cause
            }
        }

        Future<String> slow = pool.submit(() -> { Thread.sleep(5_000); return "too late"; });
        try {
            slow.get(200, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            System.out.println("timed out after 200 ms, cancelling: " + slow.cancel(true));
        } catch (ExecutionException e) {
            System.out.println("unexpected: " + e.getCause());
        }
        pool.shutdown();
        System.out.println("terminated: " + pool.awaitTermination(2, TimeUnit.SECONDS));
    }
}
```

### Example 3: Scheduled tasks: periodic sampling with a ScheduledExecutorService  ([`Example3.java`](Example3.java))

```java
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Example3 {
    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
        List<String> samples = new CopyOnWriteArrayList<>();
        AtomicInteger tick = new AtomicInteger();

        ScheduledFuture<?> sampler = scheduler.scheduleAtFixedRate(() -> {
            int t = tick.incrementAndGet();
            samples.add(String.format("t%d=%.1fV", t, 230 + 5 * Math.sin(t)));
        }, 0, 20, TimeUnit.MILLISECONDS);

        scheduler.schedule(() -> System.out.println("one-shot report after 100 ms"), 100, TimeUnit.MILLISECONDS);
        Thread.sleep(210);
        sampler.cancel(false);
        scheduler.shutdown();
        scheduler.awaitTermination(1, TimeUnit.SECONDS);
        System.out.println("collected samples every 20 ms (about 10 expected): " + (samples.size() >= 5) + ", first three " + samples.subList(0, 3));
    }
}
```

## Practice

1. Download (simulate with sleep) 20 files using a pool of 5 threads and print the total time.
2. Use `invokeAny` to return the first of three "servers" to answer.
3. Schedule a task that prints the time every second for 5 seconds.
4. What happens if you forget to call `shutdown()` on a fixed pool?

---

[⬅ Day 096](../Day-096-wait-notify-and-the-Producer-Consumer-Problem/README.md) · [🏠 Home](../README.md) · [Day 098 ➡](../Day-098-Locks-Atomic-Variables-and-Concurrent-Collections/README.md)
