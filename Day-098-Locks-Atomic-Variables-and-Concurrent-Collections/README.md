# Day 098 · Locks, Atomic Variables and Concurrent Collections

_Multithreading and Concurrency_

## java.util.concurrent.locks
| Class | Extra power over synchronized |
|-------|-------------------------------|
| `ReentrantLock` | `tryLock()`, `tryLock(timeout)`, interruptible locking, fairness, several `Condition`s |
| `ReentrantReadWriteLock` | many readers **or** one writer |
| `StampedLock` | optimistic reads |
Always unlock in `finally`:
```java
lock.lock();
try { ... } finally { lock.unlock(); }
```

## Atomic variables (lock-free, CAS-based)
`AtomicInteger.incrementAndGet()`, `addAndGet`, `compareAndSet(expected, new)`, `updateAndGet(x -> ...)`, `AtomicLong`, `AtomicBoolean`, `AtomicReference`, and `LongAdder`/`DoubleAdder` (fastest for counters under heavy contention).

## Concurrent collections
| Class | Notes |
|-------|-------|
| `ConcurrentHashMap` | fine-grained locking; `merge`, `compute`, `computeIfAbsent` are atomic |
| `CopyOnWriteArrayList` | copy on every write; great for many reads, few writes (listeners) |
| `ConcurrentLinkedQueue` | lock-free queue |
| `BlockingQueue`s | producer-consumer |
| `ConcurrentSkipListMap` | sorted concurrent map |
`Collections.synchronizedMap` locks the whole map — slower.

## Examples

### Example 1: ReentrantLock with tryLock and a ReadWriteLock cache  ([`Example1.java`](Example1.java))

```java
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Example1 {
    static final ReentrantLock printerLock = new ReentrantLock();

    static class TariffCache {
        private final Map<String, Double> rates = new HashMap<>();
        private final ReadWriteLock rw = new ReentrantReadWriteLock();
        Double get(String k) { rw.readLock().lock(); try { return rates.get(k); } finally { rw.readLock().unlock(); } }
        void put(String k, double v) { rw.writeLock().lock(); try { rates.put(k, v); } finally { rw.writeLock().unlock(); } }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread holder = new Thread(() -> {
            printerLock.lock();
            try { Thread.sleep(300); } catch (InterruptedException ignored) { } finally { printerLock.unlock(); }
        });
        holder.start();
        Thread.sleep(50);
        boolean got = printerLock.tryLock(100, TimeUnit.MILLISECONDS);     // don't wait forever
        System.out.println("got the printer within 100 ms? " + got + " -> do something else");
        holder.join();
        if (printerLock.tryLock()) {
            try { System.out.println("now the lock is free, holds count " + printerLock.getHoldCount()); } finally { printerLock.unlock(); }
        }

        TariffCache cache = new TariffCache();
        cache.put("domestic", 4.5);
        Thread[] readers = new Thread[4];
        double[] sums = new double[4];
        for (int i = 0; i < 4; i++) {
            final int id = i;
            readers[i] = new Thread(() -> { for (int k = 0; k < 10_000; k++) sums[id] += cache.get("domestic"); });
            readers[i].start();
        }
        for (Thread r : readers) r.join();
        System.out.println("readers shared the read lock, each summed " + sums[0]);
    }
}
```

### Example 2: AtomicInteger, compareAndSet and LongAdder  ([`Example2.java`](Example2.java))

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.LongAdder;

public class Example2 {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger seats = new AtomicInteger(100);
        AtomicInteger booked = new AtomicInteger();
        LongAdder attempts = new LongAdder();
        AtomicReference<String> lastBooking = new AtomicReference<>("none");

        ExecutorService pool = Executors.newFixedThreadPool(8);
        for (int u = 0; u < 400; u++) {
            final int user = u;
            pool.submit(() -> {
                attempts.increment();
                while (true) {
                    int left = seats.get();
                    if (left == 0) return;                               // sold out
                    if (seats.compareAndSet(left, left - 1)) {           // succeeds only if nobody changed it meanwhile
                        booked.incrementAndGet();
                        lastBooking.set("user-" + user);
                        return;
                    }
                }
            });
        }
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("attempts " + attempts.sum() + ", booked " + booked.get() + ", seats left " + seats.get() + " (never negative)");
        System.out.println("last booking recorded: " + lastBooking.get().startsWith("user-"));
        System.out.println("updateAndGet doubles 21 -> " + new AtomicInteger(21).updateAndGet(x -> x * 2));
    }
}
```

### Example 3: ConcurrentHashMap and CopyOnWriteArrayList  ([`Example3.java`](Example3.java))

```java
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Example3 {
    public static void main(String[] args) throws InterruptedException {
        String[] log = ("GET /home GET /java POST /login GET /home GET /python GET /java GET /home POST /login GET /java").split(" (?=GET|POST)");
        Map<String, Integer> hits = new ConcurrentHashMap<>();
        List<String> listeners = new CopyOnWriteArrayList<>(List.of("dashboard", "alerts"));

        ExecutorService pool = Executors.newFixedThreadPool(4);
        for (int copy = 0; copy < 1000; copy++)
            for (String line : log) pool.submit(() -> hits.merge(line, 1, Integer::sum));   // atomic per key
        pool.submit(() -> listeners.add("audit"));                                          // safe while others iterate
        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("hits: " + new TreeMap<>(hits));
        for (String l : listeners) if (l.equals("dashboard")) listeners.add("late-joiner");   // no ConcurrentModificationException
        System.out.println("listeners: " + listeners);
    }
}
```

## Practice

1. Count word frequencies of 10 files in parallel into one ConcurrentHashMap.
2. Replace a synchronized counter with AtomicLong and LongAdder and compare speed.
3. Implement a thread-safe ID generator with AtomicInteger.
4. When would `ReentrantLock` be better than `synchronized`?

---

[⬅ Day 097](../Day-097-Executors-Thread-Pools-Callable-and-Future/README.md) · [🏠 Home](../README.md) · [Day 099 ➡](../Day-099-Synchronizers-CountDownLatch-CyclicBarrier-Semaphore-and-ThreadLocal/README.md)
