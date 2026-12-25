# Day 082 · Primitive Streams and Parallel Streams

_Functional Programming_

## IntStream, LongStream, DoubleStream
Avoid boxing and give numeric operations: `sum()`, `average()` (OptionalDouble), `min()`, `max()`, `summaryStatistics()`, `range`, `rangeClosed`, `asDoubleStream()`.

Conversions:
- `stream.mapToInt(String::length)` → IntStream
- `intStream.boxed()` → Stream<Integer>
- `intStream.mapToObj(i -> ...)` → Stream<T>

## Parallel streams
`list.parallelStream()` or `.parallel()` splits work across CPU cores (the common ForkJoinPool).
- Worth it for **large**, CPU-heavy, independent work.
- Bad for small data, I/O, order-dependent code, or shared mutable state (race conditions!).
- `forEach` in parallel is unordered; use `forEachOrdered` if order matters.
- Always measure.

## Examples

### Example 1: IntStream and DoubleStream for numeric work  ([`Example1.java`](Example1.java))

```java
import java.util.IntSummaryStatistics;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class Example1 {
    public static void main(String[] args) {
        System.out.println("primes below 60: " + IntStream.range(2, 60).filter(n -> IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(d -> n % d == 0)).boxed().toList());
        System.out.println("sum of squares 1..10 = " + IntStream.rangeClosed(1, 10).map(x -> x * x).sum());
        System.out.println("10! = " + IntStream.rangeClosed(1, 10).asLongStream().reduce(1, (a, b) -> a * b));

        int[] marks = {67, 82, 91, 45, 78, 88, 59};
        IntSummaryStatistics s = IntStream.of(marks).summaryStatistics();
        System.out.println("marks: " + s);

        double[] samples = IntStream.range(0, 200).mapToDouble(k -> 325 * Math.sin(2 * Math.PI * 50 * k / 10_000.0)).toArray();
        double rms = Math.sqrt(DoubleStream.of(samples).map(v -> v * v).average().orElse(0));
        System.out.printf("RMS of a 325 V peak sine from 200 samples = %.2f V (theory %.2f V)%n", rms, 325 / Math.sqrt(2));
        System.out.println("table: " + IntStream.rangeClosed(1, 5).mapToObj(i -> "7x" + i + "=" + 7 * i).toList());
    }
}
```

### Example 2: Parallel streams: speed-up and the shared state trap  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class Example2 {
    static boolean isPrime(long n) {
        if (n < 2) return false;
        for (long d = 2; d * d <= n; d++) if (n % d == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long seq = LongStream.rangeClosed(1, 300_000).filter(Example2::isPrime).count();
        long t1 = System.nanoTime();
        long par = LongStream.rangeClosed(1, 300_000).parallel().filter(Example2::isPrime).count();
        long t2 = System.nanoTime();
        System.out.println("primes counted: sequential " + seq + ", parallel " + par + ", same: " + (seq == par));
        System.out.println("cores available: " + Runtime.getRuntime().availableProcessors() + " (parallel speed-up depends on them)");

        List<Integer> unsafe = new ArrayList<>();
        try {
            IntStream.range(0, 10_000).parallel().forEach(unsafe::add);      // ArrayList is not thread-safe
        } catch (RuntimeException e) {
            System.out.println("shared ArrayList crashed: " + e.getClass().getSimpleName());
        }
        System.out.println("unsafe list size " + (unsafe.size() == 10_000 ? "10000 (lucky this time)" : "is wrong: elements were lost"));
        List<Integer> safe = Collections.synchronizedList(new ArrayList<>());
        IntStream.range(0, 10_000).parallel().forEach(safe::add);
        List<Integer> best = IntStream.range(0, 10_000).parallel().boxed().toList();   // best: let the stream collect
        System.out.println("synchronized list size " + safe.size() + ", collected list size " + best.size() + ", times measured: " + ((t1 - t0) > 0 && (t2 - t1) > 0));
    }
}
```

### Example 3: Real data analysis with streams: monthly energy report  ([`Example3.java`](Example3.java))

```java
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

record DayUse(int day, String weekday, double kwh, double solarKwh) { }

public class Example3 {
    public static void main(String[] args) {
        String[] names = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        List<DayUse> month = IntStream.rangeClosed(1, 30)
            .mapToObj(d -> new DayUse(d, names[(d - 1) % 7], 18 + (d * 37 % 11) + ((d - 1) % 7 >= 5 ? 6 : 0), 10 + (d * 13 % 15)))
            .toList();

        double total = month.stream().mapToDouble(DayUse::kwh).sum();
        double solar = month.stream().mapToDouble(DayUse::solarKwh).sum();
        System.out.printf("total %.0f kWh, solar %.0f kWh (%.1f%% self-supplied)%n", total, solar, 100 * solar / total);

        Map<String, Double> byWeekday = month.stream().collect(Collectors.groupingBy(DayUse::weekday, LinkedHashMap::new, Collectors.averagingDouble(DayUse::kwh)));
        byWeekday.forEach((w, avg) -> System.out.printf("  %s avg %5.1f kWh %s%n", w, avg, "#".repeat((int) (avg / 2))));

        System.out.println("3 highest days: " + month.stream().sorted((a, b) -> Double.compare(b.kwh(), a.kwh())).limit(3).map(d -> d.day() + "(" + d.kwh() + ")").toList());
        System.out.println("days with net export: " + month.stream().filter(d -> d.solarKwh() > d.kwh()).count());
    }
}
```

## Practice

1. Compute the average, min and max of 1 million random numbers with a DoubleStream.
2. Compare sequential and parallel sums of squares for 50 million numbers.
3. Find the longest word in a text using `max(Comparator.comparingInt(String::length))`.
4. Why is `parallel().forEach(list::add)` dangerous?

---

[⬅ Day 081](../Day-081-Collectors-Grouping-Partitioning-Joining-and-toMap/README.md) · [🏠 Home](../README.md) · [Day 083 ➡](../Day-083-Optional-Avoiding-NullPointerException/README.md)
