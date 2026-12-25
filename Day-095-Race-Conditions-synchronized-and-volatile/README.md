# Day 095 · Race Conditions, synchronized and volatile

_Multithreading and Concurrency_

## Race condition
When threads read and write shared data at the same time, results depend on timing. `count++` is three steps (read, add, write); two threads can read the same old value and one update is **lost**.

## synchronized
Only one thread at a time can hold an object's **monitor lock**:
```java
synchronized void increment() { count++; }          // locks this
static synchronized void f() { }                     // locks the Class object
synchronized (lockObject) { /* critical section */ } // block: lock only what you need
```
`synchronized` gives **mutual exclusion** and **visibility** (changes made inside are seen by the next thread that takes the same lock).

## volatile
`volatile boolean running;` guarantees that every read sees the latest write (visibility), but does **not** make compound actions like `count++` atomic. Good for flags.

## Deadlock
Thread 1 holds lock A and waits for B, thread 2 holds B and waits for A → both wait forever. Prevent it by always taking locks in the **same order**, using `tryLock` with a timeout, or holding fewer locks.

## Examples

### Example 1: A lost-update race and the synchronized fix  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static class Counter {
        int unsafe = 0;
        int safe = 0;
        void incUnsafe() { unsafe++; }                    // read-modify-write: not atomic
        synchronized void incSafe() { safe++; }           // one thread at a time
    }

    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        Runnable task = () -> {
            for (int i = 0; i < 200_000; i++) { c.incUnsafe(); c.incSafe(); }
        };
        Thread[] ts = new Thread[4];
        for (int i = 0; i < ts.length; i++) { ts[i] = new Thread(task); ts[i].start(); }
        for (Thread t : ts) t.join();
        System.out.println("expected       : 800000");
        System.out.println("synchronized   : " + c.safe);
        System.out.println("unsynchronized : " + (c.unsafe == 800_000 ? "800000 (lucky run)" : "less than 800000 -> updates were lost"));
    }
}
```

### Example 2: A thread-safe bank account with synchronized blocks  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    static class Account {
        private final String id;
        private double balance;
        private final List<String> history = new ArrayList<>();
        private final Object lock = new Object();         // private lock object

        Account(String id, double balance) { this.id = id; this.balance = balance; }

        boolean withdraw(double amount) {
            synchronized (lock) {                           // check-then-act must be atomic
                if (balance < amount) return false;
                balance -= amount;
                history.add("-" + amount);
                return true;
            }
        }

        void deposit(double amount) {
            synchronized (lock) { balance += amount; history.add("+" + amount); }
        }

        double balance() { synchronized (lock) { return balance; } }
        int transactions() { synchronized (lock) { return history.size(); } }
    }

    public static void main(String[] args) throws InterruptedException {
        Account acc = new Account("SB-1", 10_000);
        int[] approved = new int[4];
        Thread[] atms = new Thread[4];
        for (int i = 0; i < 4; i++) {
            final int id = i;
            atms[i] = new Thread(() -> { for (int k = 0; k < 50; k++) if (acc.withdraw(100)) approved[id]++; });
            atms[i].start();
        }
        Thread salary = new Thread(() -> { for (int k = 0; k < 20; k++) acc.deposit(250); });
        salary.start();
        for (Thread t : atms) t.join();
        salary.join();
        int totalApproved = approved[0] + approved[1] + approved[2] + approved[3];
        System.out.println("withdrawals approved: " + totalApproved + ", final balance " + acc.balance());
        System.out.println("balance check: 10000 + 20*250 - approved*100 = " + (10_000 + 5000 - totalApproved * 100) + ", transactions " + acc.transactions());
    }
}
```

### Example 3: volatile for a stop flag, and avoiding deadlock with lock ordering  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    static volatile boolean running = true;               // without volatile the loop might never see the change

    static void transfer(Object from, Object to, String label) {
        Object first = System.identityHashCode(from) < System.identityHashCode(to) ? from : to;   // fixed global order
        Object second = first == from ? to : from;
        synchronized (first) {
            synchronized (second) {
                // move money here
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread monitor = new Thread(() -> {
            long checks = 0;
            while (running) checks++;
            System.out.println("monitor stopped after the flag changed (" + (checks > 0 ? "many" : "no") + " checks)");
        });
        monitor.start();
        Thread.sleep(50);
        running = false;
        monitor.join();

        Object accA = new Object(), accB = new Object();
        Thread t1 = new Thread(() -> { for (int i = 0; i < 100_000; i++) transfer(accA, accB, "A->B"); });
        Thread t2 = new Thread(() -> { for (int i = 0; i < 100_000; i++) transfer(accB, accA, "B->A"); });
        t1.start(); t2.start();
        t1.join(2000); t2.join(2000);
        System.out.println("opposite transfers finished without deadlock: " + (!t1.isAlive() && !t2.isAlive()));
    }
}
```

## Practice

1. Make a `synchronized` counter class and test it with 10 threads.
2. Write a program that deadlocks on purpose, then fix it with lock ordering.
3. Use a `volatile` flag to stop a background logger thread.
4. Why is `synchronized` on a `String` literal a bad idea?

---

[⬅ Day 094](../Day-094-Threads-Creating-Starting-and-Joining/README.md) · [🏠 Home](../README.md) · [Day 096 ➡](../Day-096-wait-notify-and-the-Producer-Consumer-Problem/README.md)
