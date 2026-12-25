# Day 096 · wait, notify and the Producer-Consumer Problem

_Multithreading and Concurrency_

## Coordinating threads
Inside a `synchronized` block on object `o`:
- `o.wait()` releases the lock and sleeps until notified.
- `o.notify()` wakes one waiting thread; `o.notifyAll()` wakes all.
- Always wait **in a loop** that re-checks the condition (spurious wake-ups, other threads may change the state first):
```java
synchronized (this) {
    while (queue.isEmpty()) wait();
    item = queue.remove();
    notifyAll();
}
```

## Producer-consumer
Producers put items into a bounded buffer; consumers take them out. Producers wait when it's full, consumers when it's empty. In real code use a **`BlockingQueue`** (`ArrayBlockingQueue`, `LinkedBlockingQueue`) — `put()` and `take()` do the waiting for you.

A **poison pill** (a special item) is a common way to tell consumers to stop.

## Examples

### Example 1: A bounded buffer built with wait and notifyAll  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayDeque;
import java.util.Queue;

public class Example1 {
    static class BoundedBuffer {
        private final Queue<Integer> items = new ArrayDeque<>();
        private final int capacity;
        BoundedBuffer(int capacity) { this.capacity = capacity; }

        synchronized void put(int x) throws InterruptedException {
            while (items.size() == capacity) wait();          // full: wait
            items.add(x);
            notifyAll();
        }

        synchronized int take() throws InterruptedException {
            while (items.isEmpty()) wait();                   // empty: wait
            int x = items.remove();
            notifyAll();
            return x;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BoundedBuffer buf = new BoundedBuffer(3);
        long[] consumed = new long[1];
        Thread producer = new Thread(() -> {
            try { for (int i = 1; i <= 100; i++) buf.put(i); buf.put(-1); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread consumer = new Thread(() -> {
            try {
                int x;
                while ((x = buf.take()) != -1) consumed[0] += x;   // -1 is the poison pill
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        producer.start(); consumer.start();
        producer.join(); consumer.join();
        System.out.println("sum of consumed items = " + consumed[0] + " (expected 5050)");
    }
}
```

### Example 2: BlockingQueue: a meter-reading pipeline with several consumers  ([`Example2.java`](Example2.java))

```java
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.DoubleAdder;

public class Example2 {
    record Reading(String meter, double kwh) { }
    static final Reading POISON = new Reading("STOP", 0);

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Reading> queue = new ArrayBlockingQueue<>(10);
        DoubleAdder total = new DoubleAdder();
        AtomicInteger processed = new AtomicInteger();
        int consumers = 3;

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 300; i++) queue.put(new Reading("EM-" + (i % 30), i % 10 + 0.5));
                for (int c = 0; c < consumers; c++) queue.put(POISON);      // one pill per consumer
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread[] workers = new Thread[consumers];
        for (int c = 0; c < consumers; c++) {
            workers[c] = new Thread(() -> {
                try {
                    for (Reading r = queue.take(); r != POISON; r = queue.take()) {
                        total.add(r.kwh());
                        processed.incrementAndGet();
                    }
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            });
            workers[c].start();
        }
        producer.start();
        producer.join();
        for (Thread w : workers) w.join();
        System.out.println("processed " + processed.get() + " readings, total " + total.sum() + " kWh");
    }
}
```

### Example 3: Taking turns: two threads printing odd and even numbers in order  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    private int next = 1;
    private final int max = 10;

    synchronized void print(boolean odd) throws InterruptedException {
        while (next <= max) {
            while (next <= max && (next % 2 == 1) != odd) wait();   // not my turn
            if (next > max) break;
            System.out.println(Thread.currentThread().getName() + ": " + next++);
            notifyAll();
        }
        notifyAll();
    }

    public static void main(String[] args) throws InterruptedException {
        Example3 printer = new Example3();
        Thread odd = new Thread(() -> { try { printer.print(true); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } }, "odd ");
        Thread even = new Thread(() -> { try { printer.print(false); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } }, "even");
        odd.start(); even.start();
        odd.join(); even.join();
    }
}
```

## Practice

1. Implement a ping-pong program where two threads alternate printing "ping" and "pong" 5 times.
2. Change the bounded buffer capacity to 1 and to 50 and measure the time.
3. Rewrite the first example with `LinkedBlockingQueue`.
4. Why must `wait()` be called in a loop?

---

[⬅ Day 095](../Day-095-Race-Conditions-synchronized-and-volatile/README.md) · [🏠 Home](../README.md) · [Day 097 ➡](../Day-097-Executors-Thread-Pools-Callable-and-Future/README.md)
