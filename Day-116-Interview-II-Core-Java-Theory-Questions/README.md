# Day 116 · Interview II: Core Java Theory Questions

_Interview Preparation_

## Top questions with short answers
| # | Question | Answer in brief |
|---|----------|-----------------|
| 1 | JDK vs JRE vs JVM? | JVM runs bytecode; JRE = JVM + libraries; JDK = JRE + compiler and tools |
| 2 | Why is Java platform independent? | compiles to bytecode that any JVM can run |
| 3 | Is Java pure object-oriented? | no: primitives and static members exist |
| 4 | `==` vs `equals`? | reference comparison vs content comparison (if overridden) |
| 5 | Why is String immutable? | pool sharing, security, thread safety, cached hash |
| 6 | String vs StringBuilder vs StringBuffer? | immutable / mutable fast / mutable synchronized |
| 7 | Is Java pass-by-value? | always; for objects the reference is copied |
| 8 | Overloading vs overriding? | compile-time, same name different params / run-time, same signature in subclass |
| 9 | Abstract class vs interface? | state + constructors + single inheritance / contracts, multiple inheritance, default methods |
| 10 | `final`, `finally`, `finalize`? | constant/no override/no subclass; always-run block; deprecated GC hook |
| 11 | Checked vs unchecked exceptions? | must be handled/declared vs RuntimeException family |
| 12 | Can we override static or private methods? | no (static is hidden, private is not inherited) |
| 13 | Why `main` is static? | the JVM calls it without creating an object |
| 14 | What is a constructor chain? | `this(...)` and `super(...)` calls up to Object |
| 15 | Composition vs inheritance? | HAS-A, flexible / IS-A, tight coupling |
| 16 | What is a marker interface? | no methods; tags a class (`Serializable`) |
| 17 | `transient` and `volatile`? | skip in serialization / visibility across threads |
| 18 | What is a record? | immutable data class with generated members |
| 19 | Sealed classes? | restrict which classes may extend a type |
| 20 | Type erasure? | generic types removed after compilation |
| 21 | `Comparable` vs `Comparator`? | natural order inside the class / external, many orders |
| 22 | Fail-fast vs fail-safe iterators? | throw ConcurrentModificationException / work on a copy or concurrent structure |
| 23 | What is a functional interface? | one abstract method; target of lambdas |
| 24 | `map` vs `flatMap`? | one-to-one / one-to-many flattened |
| 25 | Intermediate vs terminal stream operations? | lazy, return streams / trigger processing |
| 26 | What is the diamond problem? | conflicting defaults from two interfaces; class must override |
| 27 | Heap vs stack? | objects, shared, GC / frames and locals, per thread |
| 28 | What triggers garbage collection? | unreachable objects, memory pressure; `System.gc()` is a hint |
| 29 | Process vs thread? | separate memory / shared memory inside a process |
| 30 | `sleep` vs `wait`? | keeps the lock, Thread method / releases the lock, Object method, needs synchronized |
| 31 | What is a deadlock? | threads waiting for each other's locks forever |
| 32 | `synchronized` vs `ReentrantLock`? | simple, block scoped / tryLock, fairness, conditions |
| 33 | `Runnable` vs `Callable`? | no result / returns a value and may throw |
| 34 | What are virtual threads? | cheap JVM-managed threads for blocking tasks (Java 21) |
| 35 | Singleton in Java? | enum or lazy holder idiom |

## Examples

### Example 1: How HashMap works: buckets, hashing and resizing  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Example1 {
    static class MiniHashMap<K, V> {                         // a simplified teaching version
        private record Entry<K, V>(K key, V value) { }
        private List<LinkedList<Entry<K, V>>> buckets = newBuckets(4);
        private int size;

        private static <K, V> List<LinkedList<Entry<K, V>>> newBuckets(int n) {
            List<LinkedList<Entry<K, V>>> b = new ArrayList<>();
            for (int i = 0; i < n; i++) b.add(new LinkedList<>());
            return b;
        }

        private int index(Object key, int n) {
            int h = key.hashCode();
            h ^= (h >>> 16);                                   // spread the high bits like java.util.HashMap
            return h & (n - 1);                                // n is a power of two
        }

        void put(K key, V value) {
            LinkedList<Entry<K, V>> bucket = buckets.get(index(key, buckets.size()));
            bucket.removeIf(e -> e.key().equals(key));         // equals decides "same key"
            bucket.add(new Entry<>(key, value));
            if (++size > buckets.size() * 0.75) resize();     // load factor 0.75
        }

        V get(K key) {
            for (Entry<K, V> e : buckets.get(index(key, buckets.size()))) if (e.key().equals(key)) return e.value();
            return null;
        }

        private void resize() {
            List<LinkedList<Entry<K, V>>> old = buckets;
            buckets = newBuckets(old.size() * 2);
            size = 0;
            System.out.println("  resize to " + buckets.size() + " buckets");
            for (LinkedList<Entry<K, V>> b : old) for (Entry<K, V> e : b) put(e.key(), e.value());
        }

        String layout() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < buckets.size(); i++) if (!buckets.get(i).isEmpty()) sb.append(i).append(":").append(buckets.get(i).stream().map(Entry::key).toList()).append(" ");
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        MiniHashMap<String, Integer> m = new MiniHashMap<>();
        String[] keys = {"EE", "CS", "ME", "CE", "ECE", "IT", "CHE"};
        for (int i = 0; i < keys.length; i++) m.put(keys[i], 60 + i * 10);
        m.put("EE", 75);                                       // same key: value replaced
        System.out.println("get EE = " + m.get("EE") + ", get IT = " + m.get("IT") + ", get XX = " + m.get("XX"));
        System.out.println("bucket layout: " + m.layout());
        System.out.println("\"Aa\".hashCode() == \"BB\".hashCode(): " + ("Aa".hashCode() == "BB".hashCode()) + " -> a collision, solved by equals()");
    }
}
```

### Example 2: String immutability, intern and why char[] for passwords  ([`Example2.java`](Example2.java))

```java
import java.util.Arrays;

public class Example2 {
    public static void main(String[] args) {
        String a = "power";
        String b = a;
        a = a + "grid";
        System.out.println("b still refers to the old object: " + b + " | a = " + a);

        String built = new StringBuilder("po").append("wer").toString();
        System.out.println("built == \"power\": " + (built == "power".intern() ? "same" : "different") + ", after intern(): " + (built.intern() == "power"));

        char[] password = {'s', 'e', 'c', 'r', 'e', 't'};
        System.out.println("using password of length " + password.length);
        Arrays.fill(password, '\0');                             // we can wipe it; a String would stay in memory
        System.out.println("wiped: " + Arrays.toString(password).replace("\u0000", "_"));

        System.out.println("hash of \"power\" is cached after first use: " + ("power".hashCode() == "power".hashCode()));
    }
}
```

### Example 3: Concurrency theory demos: sleep vs wait and the volatile visibility idea  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    private final Object lock = new Object();
    private boolean ready = false;

    void demo() throws InterruptedException {
        Thread waiter = new Thread(() -> {
            synchronized (lock) {
                while (!ready) {
                    try { lock.wait(); } catch (InterruptedException e) { return; }     // releases the lock while waiting
                }
                System.out.println("  waiter: woke up because ready = true");
            }
        });
        waiter.start();
        Thread.sleep(50);
        synchronized (lock) {                                    // possible only because wait() released the lock
            System.out.println("  main got the lock while the waiter was waiting");
            ready = true;
            lock.notifyAll();
        }
        waiter.join();

        Thread sleeper = new Thread(() -> {
            synchronized (lock) {
                try { Thread.sleep(100); } catch (InterruptedException e) { return; }   // keeps the lock while sleeping
            }
        });
        sleeper.start();
        Thread.sleep(20);
        long t0 = System.nanoTime();
        synchronized (lock) { }                                  // must wait until the sleeper leaves
        System.out.println("  main waited about " + ((System.nanoTime() - t0) / 1_000_000 > 30 ? "until the sleeper released the lock" : "?"));
        sleeper.join();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("wait(): releases the monitor, needs synchronized, woken by notify");
        System.out.println("sleep(): keeps any monitor it holds, wakes up after the time");
        new Example3().demo();
    }
}
```

## Practice

1. Explain HashMap's put() step by step on a whiteboard.
2. Prepare a 1-minute answer for "What happens when you type java Main?".
3. Write the difference between ArrayList and LinkedList with complexities.
4. Explain why equals and hashCode must be overridden together, with an example.

---

[⬅ Day 115](../Day-115-Interview-I-Predict-the-Output-Tricky-Questions/README.md) · [🏠 Home](../README.md) · [Day 117 ➡](../Day-117-Interview-III-Java-8-Streams-and-Collections-Questions/README.md)
