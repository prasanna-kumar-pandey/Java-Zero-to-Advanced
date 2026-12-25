# Day 080 · The Stream API: Creating, Intermediate and Terminal Operations

_Functional Programming_

## A stream is a pipeline over data
```java
List<String> result = names.stream()      // source
    .filter(n -> n.length() > 3)          // intermediate (lazy)
    .map(String::toUpperCase)             // intermediate
    .sorted()                             // intermediate
    .toList();                            // terminal: runs the pipeline
```
- Streams **don't store** data and **don't modify** the source.
- Intermediate operations are **lazy**; nothing happens until a terminal operation.
- A stream can be used **once**.

## Creating streams
`list.stream()`, `Arrays.stream(arr)`, `Stream.of(a, b, c)`, `IntStream.range(0, 10)`, `rangeClosed`, `Stream.iterate(seed, f)`, `Stream.generate(supplier)`, `Files.lines(path)`, `str.chars()`, `map.entrySet().stream()`.

## Intermediate operations
`filter`, `map`, `mapToInt/Double/Obj`, `flatMap`, `distinct`, `sorted()`, `sorted(cmp)`, `peek`, `limit`, `skip`, `takeWhile`, `dropWhile` (9), `boxed`.

## Terminal operations
`forEach`, `collect`, `toList()` (16), `toArray`, `reduce`, `count`, `min`, `max`, `findFirst`, `findAny`, `anyMatch`, `allMatch`, `noneMatch`, `sum`/`average` (primitive streams).

## Examples

### Example 1: Filter, map, sorted, limit and terminal operations  ([`Example1.java`](Example1.java))

```java
import java.util.List;

record Order(String id, String city, double amount, boolean paid) { }

public class Example1 {
    public static void main(String[] args) {
        List<Order> orders = List.of(
            new Order("O1", "Delhi", 2450, true), new Order("O2", "Pune", 890, false),
            new Order("O3", "Delhi", 15_200, true), new Order("O4", "Jaipur", 4300, true),
            new Order("O5", "Pune", 7600, true), new Order("O6", "Kochi", 320, false));

        List<String> bigPaid = orders.stream()
            .filter(Order::paid)
            .filter(o -> o.amount() > 2000)
            .sorted((a, b) -> Double.compare(b.amount(), a.amount()))
            .map(o -> o.id() + "@" + o.city())
            .limit(3)
            .toList();
        System.out.println("top paid orders > 2000: " + bigPaid);

        System.out.println("count unpaid       : " + orders.stream().filter(o -> !o.paid()).count());
        System.out.println("total revenue      : " + orders.stream().filter(Order::paid).mapToDouble(Order::amount).sum());
        System.out.println("distinct cities    : " + orders.stream().map(Order::city).distinct().sorted().toList());
        System.out.println("any order > 10000? : " + orders.stream().anyMatch(o -> o.amount() > 10_000));
        System.out.println("all above 100?     : " + orders.stream().allMatch(o -> o.amount() > 100));
        System.out.println("first Pune order   : " + orders.stream().filter(o -> o.city().equals("Pune")).findFirst().map(Order::id).orElse("none"));
        System.out.println("smallest order     : " + orders.stream().min((a, b) -> Double.compare(a.amount(), b.amount())).orElseThrow());
    }
}
```

### Example 2: Creating streams in different ways, and laziness  ([`Example2.java`](Example2.java))

```java
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Example2 {
    public static void main(String[] args) {
        System.out.println("Stream.of     : " + Stream.of("R", "Y", "B").map(p -> p + "-phase").toList());
        System.out.println("Arrays.stream : " + Arrays.stream(new int[] {3, 1, 4, 1, 5}).sorted().boxed().toList());
        System.out.println("range         : " + IntStream.range(0, 5).boxed().toList() + ", rangeClosed sum " + IntStream.rangeClosed(1, 100).sum());
        System.out.println("iterate x2    : " + Stream.iterate(1, x -> x * 2).limit(11).toList());
        System.out.println("iterate pred  : " + Stream.iterate(1, x -> x < 200, x -> x * 3).toList());
        System.out.println("generate      : " + Stream.generate(() -> "ok").limit(3).toList());
        System.out.println("chars         : " + "volt".chars().mapToObj(c -> (char) c).toList());
        System.out.println("takeWhile     : " + Stream.of(2, 4, 6, 7, 8, 10).takeWhile(x -> x % 2 == 0).toList()
                + ", dropWhile " + Stream.of(2, 4, 6, 7, 8, 10).dropWhile(x -> x % 2 == 0).toList());

        System.out.println("laziness: only as many elements as needed are processed:");
        int first = Stream.of(5, 12, 8, 30, 2)
            .peek(x -> System.out.println("  looking at " + x))
            .filter(x -> x > 10)
            .findFirst().orElse(-1);
        System.out.println("first > 10 = " + first);
    }
}
```

### Example 3: reduce, flatMap and a stream can be used only once  ([`Example3.java`](Example3.java))

```java
import java.util.List;
import java.util.stream.Stream;

public class Example3 {
    public static void main(String[] args) {
        List<Integer> nums = List.of(4, 8, 15, 16, 23, 42);
        int sum = nums.stream().reduce(0, Integer::sum);
        int product = nums.stream().limit(4).reduce(1, (a, b) -> a * b);
        int max = nums.stream().reduce(Integer.MIN_VALUE, Integer::max);
        String joined = nums.stream().map(String::valueOf).reduce("", (a, b) -> a.isEmpty() ? b : a + "-" + b);
        System.out.println("sum " + sum + ", product of first four " + product + ", max " + max + ", joined " + joined);

        List<List<String>> timetable = List.of(List.of("Maths", "Java"), List.of("Machines", "Java", "Lab"), List.of("Power Systems"));
        System.out.println("flatMap: " + timetable.stream().flatMap(List::stream).distinct().sorted().toList());
        System.out.println("words from sentences: " + Stream.of("java is fast", "java is fun").flatMap(s -> Stream.of(s.split(" "))).distinct().toList());

        Stream<Integer> once = nums.stream();
        System.out.println("first use: count " + once.count());
        try {
            once.count();
        } catch (IllegalStateException e) {
            System.out.println("second use fails: " + e.getMessage());
        }
    }
}
```

## Practice

1. From a list of numbers, get the squares of the odd numbers, sorted descending.
2. Find the second highest salary using streams.
3. Count how many words in a sentence start with a vowel.
4. Generate the first 15 Fibonacci numbers with `Stream.iterate`.

---

[⬅ Day 079](../Day-079-Method-References-and-Built-in-Functional-Interfaces/README.md) · [🏠 Home](../README.md) · [Day 081 ➡](../Day-081-Collectors-Grouping-Partitioning-Joining-and-toMap/README.md)
