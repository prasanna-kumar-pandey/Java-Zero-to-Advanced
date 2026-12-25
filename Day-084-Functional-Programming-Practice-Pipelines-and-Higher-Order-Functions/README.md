# Day 084 · Functional Programming Practice: Pipelines and Higher-Order Functions

_Functional Programming_

## Higher-order functions
Functions that take or return functions: `Comparator.comparing(fn)`, `andThen`, a method returning a `Predicate`, **currying** (`Function<A, Function<B, C>>`), **memoization** wrappers.

## Pure functions and immutability
A pure function's output depends only on its input and it has no side effects → easy to test, cache and parallelise. Streams + records + immutable collections encourage this style.

## Today's examples
1. A text analysis pipeline (word stats with streams).
2. Functions that build functions: currying, a validator factory and memoization.
3. A mini event-processing pipeline with grouping and windows.

## Examples

### Example 1: A text analysis pipeline  ([`Example1.java`](Example1.java))

```java
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Example1 {
    public static void main(String[] args) {
        String text = """
            Java is a high level, class based, object oriented programming language.
            Java applications are compiled to bytecode that can run on any Java virtual machine.
            The language syntax is similar to C and C++, but Java has fewer low level facilities.
            """;
        var words = Arrays.stream(text.toLowerCase().split("[^a-z+]+")).filter(w -> !w.isBlank()).toList();
        System.out.println("words: " + words.size() + ", distinct: " + words.stream().distinct().count());

        Map<String, Long> freq = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("top 4: " + freq.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
            .limit(4).map(e -> e.getKey() + "=" + e.getValue()).toList());
        System.out.println("longest: " + words.stream().max(Comparator.comparingInt(String::length)).orElse(""));
        System.out.println("by length: " + words.stream().distinct().collect(Collectors.groupingBy(String::length, Collectors.counting())));
        System.out.printf("average word length %.2f%n", words.stream().mapToInt(String::length).average().orElse(0));
    }
}
```

### Example 2: Functions that create functions: currying, factories and memoization  ([`Example2.java`](Example2.java))

```java
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

public class Example2 {
    static Predicate<String> lengthBetween(int lo, int hi) { return s -> s.length() >= lo && s.length() <= hi; }
    static Predicate<String> matches(String regex) { return s -> s.matches(regex); }

    static <T, R> Function<T, R> memoize(Function<T, R> f) {
        Map<T, R> cache = new HashMap<>();
        return x -> cache.computeIfAbsent(x, f);
    }

    public static void main(String[] args) {
        Function<Double, Function<Double, Double>> power = v -> i -> v * i;         // curried
        Function<Double, Double> at230 = power.apply(230.0);
        System.out.println("P at 230 V for 5 A and 13 A: " + at230.apply(5.0) + ", " + at230.apply(13.0));

        Predicate<String> username = lengthBetween(4, 12).and(matches("[a-z][a-z0-9_]*"));
        for (String u : new String[] {"prasanna_k", "ab", "9lives", "grid_master_2026"}) System.out.println(u + " valid? " + username.test(u));

        int[] calls = {0};
        Function<Integer, Long> slowSquare = n -> { calls[0]++; return (long) n * n; };
        Function<Integer, Long> fast = memoize(slowSquare);
        long sum = 0;
        for (int i = 0; i < 1000; i++) sum += fast.apply(i % 10);
        System.out.println("sum " + sum + " computed with only " + calls[0] + " real calls");
    }
}
```

### Example 3: Event processing: windows and alerts with streams  ([`Example3.java`](Example3.java))

```java
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

record Event(int second, String sensor, double value) { }

public class Example3 {
    public static void main(String[] args) {
        List<Event> events = IntStream.range(0, 60)
            .mapToObj(s -> new Event(s, s % 3 == 0 ? "TEMP" : s % 3 == 1 ? "VOLT" : "CURR",
                    s % 3 == 0 ? 60 + s * 0.4 : s % 3 == 1 ? 230 + Math.sin(s) * 12 : 10 + (s % 7)))
            .toList();

        Map<Integer, Map<String, Double>> windows = events.stream().collect(Collectors.groupingBy(
            e -> e.second() / 15 * 15, TreeMap::new,
            Collectors.groupingBy(Event::sensor, TreeMap::new, Collectors.averagingDouble(Event::value))));
        windows.forEach((start, avg) -> System.out.printf("t=%2d-%2d s  %s%n", start, start + 14,
            avg.entrySet().stream().map(e -> String.format("%s %.1f", e.getKey(), e.getValue())).collect(Collectors.joining(" | "))));

        List<String> alerts = events.stream()
            .filter(e -> (e.sensor().equals("TEMP") && e.value() > 80) || (e.sensor().equals("VOLT") && Math.abs(e.value() - 230) > 10))
            .map(e -> "t=" + e.second() + " " + e.sensor() + "=" + String.format("%.1f", e.value()))
            .toList();
        System.out.println(alerts.size() + " alerts, first three: " + alerts.subList(0, Math.min(3, alerts.size())));
    }
}
```

## Practice

1. Write a curried function for simple interest: rate → years → principal → interest.
2. Build a `Map<String, Predicate<Integer>>` of named rules and test numbers against all of them.
3. Memoize a recursive function (hint: the cache must be used inside the recursion).
4. Rewrite an old loop-based program of yours with streams.

---

[⬅ Day 083](../Day-083-Optional-Avoiding-NullPointerException/README.md) · [🏠 Home](../README.md) · [Day 085 ➡](../Day-085-Date-and-Time-the-java-time-API/README.md)
