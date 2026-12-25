# Day 100 · CompletableFuture: Asynchronous Pipelines

_Multithreading and Concurrency_

## Asynchronous programming without blocking
```java
CompletableFuture<Double> price = CompletableFuture.supplyAsync(() -> fetchPrice());   // runs on a pool
price.thenApply(p -> p * 1.18)              // transform (like map)
     .thenAccept(p -> show(p))              // consume
     .exceptionally(ex -> { log(ex); return null; });
```
| Method | Purpose |
|--------|---------|
| `supplyAsync`, `runAsync` | start (optionally with your own executor) |
| `thenApply`, `thenAccept`, `thenRun` | continue with the result |
| `thenCompose` | chain another async call (flatMap) |
| `thenCombine` | combine two independent futures |
| `allOf`, `anyOf` | wait for all / the first |
| `exceptionally`, `handle`, `whenComplete` | errors |
| `orTimeout`, `completeOnTimeout` (9) | time limits |
| `join()` / `get()` | wait (join throws unchecked) |

Use it for calling several services in parallel, background I/O and building non-blocking pipelines.

## Examples

### Example 1: supplyAsync, thenApply, thenCombine and join  ([`Example1.java`](Example1.java))

```java
import java.util.concurrent.CompletableFuture;

public class Example1 {
    static double fetchSolarForecast() { sleep(120); return 42.5; }      // kWh, pretend remote call
    static double fetchLoadForecast() { sleep(100); return 58.0; }
    static double fetchTariff() { sleep(80); return 7.4; }

    static void sleep(long ms) { try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } }

    public static void main(String[] args) {
        long t0 = System.nanoTime();
        CompletableFuture<Double> solar = CompletableFuture.supplyAsync(Example1::fetchSolarForecast);
        CompletableFuture<Double> load = CompletableFuture.supplyAsync(Example1::fetchLoadForecast);
        CompletableFuture<Double> tariff = CompletableFuture.supplyAsync(Example1::fetchTariff);

        CompletableFuture<String> plan = solar.thenCombine(load, (s, l) -> l - s)       // grid import needed
            .thenCombine(tariff, (importKwh, rate) -> String.format("import %.1f kWh, cost Rs %.2f", importKwh, importKwh * rate))
            .thenApply(s -> "Tomorrow: " + s);

        System.out.println(plan.join());
        long parallelMs = (System.nanoTime() - t0) / 1_000_000;

        long t1 = System.nanoTime();
        double seq = fetchLoadForecast() - fetchSolarForecast() + fetchTariff() * 0;   // the same calls one after another
        long sequentialMs = (System.nanoTime() - t1) / 1_000_000;
        System.out.println("async version faster than calling one after another: " + (parallelMs < sequentialMs) + " (" + seq + " kWh either way)");
    }
}
```

### Example 2: thenCompose, allOf and error handling  ([`Example2.java`](Example2.java))

```java
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Example2 {
    static final Map<String, String> userToMeter = Map.of("u1", "EM-7", "u2", "EM-9", "u3", "EM-404");
    static final Map<String, Double> meterReading = Map.of("EM-7", 1520.5, "EM-9", 880.0);

    static CompletableFuture<String> findMeter(String user, ExecutorService ex) {
        return CompletableFuture.supplyAsync(() -> userToMeter.get(user), ex);
    }

    static CompletableFuture<Double> readMeter(String meter, ExecutorService ex) {
        return CompletableFuture.supplyAsync(() -> {
            Double r = meterReading.get(meter);
            if (r == null) throw new IllegalStateException("meter " + meter + " offline");
            return r;
        }, ex);
    }

    public static void main(String[] args) {
        try (ExecutorService ex = Executors.newFixedThreadPool(4)) {
            List<CompletableFuture<String>> jobs = List.of("u1", "u2", "u3").stream()
                .map(u -> findMeter(u, ex)
                    .thenCompose(m -> readMeter(m, ex))                       // async call depending on the first
                    .thenApply(r -> u + ": " + r + " kWh")
                    .exceptionally(e -> u + ": failed (" + e.getCause().getMessage() + ")"))
                .toList();
            CompletableFuture.allOf(jobs.toArray(new CompletableFuture<?>[0])).join();    // wait for all
            jobs.forEach(j -> System.out.println(j.join()));

            int zero = jobs.size() - 3;
            String handled = CompletableFuture.supplyAsync(() -> 10 / zero, ex)
                .handle((v, e) -> e == null ? "value " + v : "handled " + e.getCause().getClass().getSimpleName())
                .join();
            System.out.println(handled);
        }
    }
}
```

### Example 3: Timeouts and anyOf: the fastest mirror wins  ([`Example3.java`](Example3.java))

```java
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class Example3 {
    static CompletableFuture<String> mirror(String name, long delayMs) {
        return CompletableFuture.supplyAsync(() -> {
            try { Thread.sleep(delayMs); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            return name;
        });
    }

    public static void main(String[] args) {
        CompletableFuture<Object> fastest = CompletableFuture.anyOf(mirror("mirror-mumbai", 150), mirror("mirror-delhi", 40), mirror("mirror-chennai", 300));
        System.out.println("downloaded from " + fastest.join());

        String withDefault = mirror("slow-server", 2000).completeOnTimeout("cached copy", 100, TimeUnit.MILLISECONDS).join();
        System.out.println("completeOnTimeout -> " + withDefault);

        String failed = mirror("slow-server", 2000).orTimeout(100, TimeUnit.MILLISECONDS)
            .exceptionally(e -> "gave up: " + e.getClass().getSimpleName()).join();
        System.out.println("orTimeout -> " + failed);
    }
}
```

## Practice

1. Fetch weather, traffic and news "in parallel" (simulate with sleep) and combine them into one message.
2. Chain `thenCompose` to get a user, then their orders, then the order total.
3. Add `exceptionally` to return a default when a call fails.
4. What is the difference between `thenApply` and `thenCompose`?

---

[⬅ Day 099](../Day-099-Synchronizers-CountDownLatch-CyclicBarrier-Semaphore-and-ThreadLocal/README.md) · [🏠 Home](../README.md) · [Day 101 ➡](../Day-101-Virtual-Threads-and-Structured-Thinking-about-Concurrency-Java-21/README.md)
