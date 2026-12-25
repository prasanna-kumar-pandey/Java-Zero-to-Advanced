# Day 094 · Threads: Creating, Starting and Joining

_Multithreading and Concurrency_

## Process vs thread
A **process** is a running program with its own memory. A **thread** is a path of execution inside a process; threads share the heap (objects) but each has its own stack. Multithreading gives responsiveness (UI + background work), throughput (use all CPU cores) and simpler handling of many simultaneous tasks (servers).

## Creating threads
```java
class Worker extends Thread { public void run() { ... } }      // 1. extend Thread
new Worker().start();

Runnable task = () -> System.out.println("work");               // 2. Runnable (preferred)
Thread t = new Thread(task, "worker-1");
t.start();                     // start() creates a new thread; calling run() directly does NOT
t.join();                      // wait for it to finish
```

## Useful methods
`Thread.currentThread().getName()`, `setName`, `setPriority` (a hint), `setDaemon(true)` (doesn't keep the JVM alive), `Thread.sleep(ms)`, `interrupt()` / `isInterrupted()`, `isAlive()`, `getState()`.

## Life cycle
`NEW` → `start()` → `RUNNABLE` ⇄ (`BLOCKED` on a lock, `WAITING` in `join/wait`, `TIMED_WAITING` in `sleep`) → `TERMINATED`.

The **order** in which threads run is decided by the OS scheduler and is **not predictable**.

## Examples

### Example 1: Three ways to create a thread, and start vs run  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static class Downloader extends Thread {
        Downloader(String name) { super(name); }
        @Override public void run() { System.out.println("  " + getName() + " running in its own thread"); }
    }

    static class Uploader implements Runnable {
        @Override public void run() { System.out.println("  uploader running in " + Thread.currentThread().getName()); }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread a = new Downloader("downloader");
        Thread b = new Thread(new Uploader(), "uploader-thread");
        Thread c = new Thread(() -> System.out.println("  lambda task in " + Thread.currentThread().getName()), "lambda-thread");
        a.start(); a.join();                  // join one by one so the output order is fixed
        b.start(); b.join();
        c.start(); c.join();

        Thread d = new Thread(() -> System.out.println("  run() called directly executes in " + Thread.currentThread().getName()));
        d.run();                              // no new thread! runs in main
        System.out.println("main finished, state of a: " + a.getState());
    }
}
```

### Example 2: Splitting work across threads and joining the results  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) throws InterruptedException {
        int n = 40_000_000, parts = 4;
        long[] partial = new long[parts];
        Thread[] workers = new Thread[parts];
        long t0 = System.nanoTime();
        for (int p = 0; p < parts; p++) {
            final int id = p;
            workers[p] = new Thread(() -> {
                long sum = 0;
                for (int i = id; i < n; i += parts) sum += (long) i * i % 7;    // each thread takes every 4th number
                partial[id] = sum;                                             // each writes only its own slot
            });
            workers[p].start();
        }
        for (Thread w : workers) w.join();                                     // wait for all
        long total = 0;
        for (long s : partial) total += s;
        long t1 = System.nanoTime();

        long check = 0;
        for (int i = 0; i < n; i++) check += (long) i * i % 7;
        long t2 = System.nanoTime();
        System.out.println("parallel total " + total + ", single-thread total " + check + ", equal: " + (total == check));
        System.out.println("both timings measured: " + ((t1 - t0) > 0 && (t2 - t1) > 0));
    }
}
```

### Example 3: Thread states, sleep, interrupt and daemon threads  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) throws InterruptedException {
        Thread sleeper = new Thread(() -> {
            try {
                Thread.sleep(10_000);
                System.out.println("  woke up normally");
            } catch (InterruptedException e) {
                System.out.println("  interrupted while sleeping -> cleaning up and stopping");
            }
        });
        System.out.println("before start: " + sleeper.getState());
        sleeper.start();
        Thread.sleep(100);
        System.out.println("while sleeping: " + sleeper.getState());
        sleeper.interrupt();                    // the polite way to ask a thread to stop
        sleeper.join();
        System.out.println("after join: " + sleeper.getState() + ", alive " + sleeper.isAlive());

        Thread heartbeat = new Thread(() -> {
            while (true) {
                try { Thread.sleep(50); } catch (InterruptedException e) { return; }
            }
        });
        heartbeat.setDaemon(true);              // daemon threads don't keep the JVM running
        heartbeat.start();
        System.out.println("daemon? " + heartbeat.isDaemon() + " -> the program can end while it still runs");
    }
}
```

## Practice

1. Start 5 threads that each print their name and a number 1–3, and observe different orders.
2. Count primes up to 10 million with 1, 2, 4 and 8 threads and compare times.
3. Write a countdown thread that can be stopped early with `interrupt()`.
4. What is the difference between `start()` and `run()`?

---

[⬅ Day 093](../Day-093-CSV-Processing-and-a-Mini-Report-Generator/README.md) · [🏠 Home](../README.md) · [Day 095 ➡](../Day-095-Race-Conditions-synchronized-and-volatile/README.md)
