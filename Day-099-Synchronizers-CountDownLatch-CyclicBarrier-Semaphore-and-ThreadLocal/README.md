# Day 099 · Synchronizers: CountDownLatch, CyclicBarrier, Semaphore and ThreadLocal

_Multithreading and Concurrency_

## Coordination helpers in java.util.concurrent
| Class | Purpose | Analogy |
|-------|---------|---------|
| `CountDownLatch(n)` | wait until n events happen (`countDown()`, `await()`); one-shot | starting a race after all runners are ready |
| `CyclicBarrier(n, action)` | n threads wait for each other, then continue; reusable | a group that meets at every checkpoint |
| `Semaphore(permits)` | limit how many threads use a resource (`acquire`, `release`) | parking lot with N spaces |
| `Phaser` | flexible multi-phase barrier | |
| `Exchanger` | two threads swap objects | |

## ThreadLocal
Each thread has **its own copy** of the variable: `ThreadLocal.withInitial(() -> new SimpleDateFormat(...))`, request contexts, per-thread buffers. Remove values (`remove()`) in thread pools to avoid leaks.

## Examples

### Example 1: CountDownLatch: wait for all services to start  ([`Example1.java`](Example1.java))

```java
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Example1 {
    public static void main(String[] args) throws InterruptedException {
        List<String> services = List.of("database", "message-broker", "cache", "scada-gateway");
        CountDownLatch ready = new CountDownLatch(services.size());
        AtomicInteger order = new AtomicInteger();
        for (String s : services) {
            new Thread(() -> {
                try { Thread.sleep(20 + s.length() * 5L); } catch (InterruptedException e) { return; }
                order.incrementAndGet();
                ready.countDown();                      // one service is up
            }).start();
        }
        boolean all = ready.await(2, TimeUnit.SECONDS);   // main waits for the count to reach 0
        System.out.println("all " + order.get() + " services up: " + all + " -> accepting requests");
    }
}
```

### Example 2: CyclicBarrier: a simulation where all workers finish each step together  ([`Example2.java`](Example2.java))

```java
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class Example2 {
    public static void main(String[] args) throws InterruptedException {
        int buses = 3, steps = 4;
        double[] voltage = {1.0, 1.0, 1.0};
        double[] next = new double[buses];
        CyclicBarrier barrier = new CyclicBarrier(buses, () -> {          // runs once per step, after all arrive
            System.arraycopy(next, 0, voltage, 0, buses);
            System.out.printf("  step done: V = [%.4f, %.4f, %.4f]%n", voltage[0], voltage[1], voltage[2]);
        });
        Thread[] ts = new Thread[buses];
        for (int b = 0; b < buses; b++) {
            final int bus = b;
            ts[b] = new Thread(() -> {
                try {
                    for (int s = 0; s < steps; s++) {
                        double load = 0.02 * (bus + 1);
                        double neighbours = (voltage[(bus + 1) % buses] + voltage[(bus + 2) % buses]) / 2;
                        next[bus] = 0.5 * neighbours + 0.5 - load;     // toy relaxation update
                        barrier.await();                                // wait for the other buses
                    }
                } catch (InterruptedException | BrokenBarrierException e) { Thread.currentThread().interrupt(); }
            });
            ts[b].start();
        }
        for (Thread t : ts) t.join();
        System.out.println("all buses completed " + steps + " synchronized steps");
    }
}
```

### Example 3: Semaphore limits concurrent users, ThreadLocal gives each thread its own data  ([`Example3.java`](Example3.java))

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Example3 {
    static final Semaphore chargers = new Semaphore(3);          // only 3 EV chargers
    static final AtomicInteger inUse = new AtomicInteger(), maxSeen = new AtomicInteger();
    static final ThreadLocal<StringBuilder> threadLog = ThreadLocal.withInitial(StringBuilder::new);

    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        for (int car = 1; car <= 12; car++) {
            final int id = car;
            pool.submit(() -> {
                try {
                    chargers.acquire();
                    try {
                        int now = inUse.incrementAndGet();
                        maxSeen.accumulateAndGet(now, Math::max);
                        threadLog.get().append("car").append(id).append(' ');      // per-thread, no locking needed
                        Thread.sleep(20);
                        inUse.decrementAndGet();
                    } finally {
                        chargers.release();
                    }
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                finally { threadLog.remove(); }                                    // important in pools
            });
        }
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("12 cars charged; the most charging at the same time: " + maxSeen.get() + " (limit 3)");
    }
}
```

## Practice

1. Use a CountDownLatch so 5 runner threads all start at the same moment.
2. Limit a "database" to 2 simultaneous connections with a Semaphore.
3. Use a CyclicBarrier to run 3 rounds of a game with 4 players.
4. Give each thread its own `Random` with ThreadLocal.

---

[⬅ Day 098](../Day-098-Locks-Atomic-Variables-and-Concurrent-Collections/README.md) · [🏠 Home](../README.md) · [Day 100 ➡](../Day-100-CompletableFuture-Asynchronous-Pipelines/README.md)
