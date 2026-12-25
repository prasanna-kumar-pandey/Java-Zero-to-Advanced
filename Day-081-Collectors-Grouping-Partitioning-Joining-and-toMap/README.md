# Day 081 · Collectors: Grouping, Partitioning, Joining and toMap

_Functional Programming_

## collect(Collectors.xxx)
| Collector | Result |
|-----------|--------|
| `toList()`, `toSet()`, `toCollection(TreeSet::new)` | collections |
| `toMap(keyFn, valueFn)`, `toMap(k, v, mergeFn)`, `toMap(k, v, merge, TreeMap::new)` | maps (duplicate keys need a merge function!) |
| `joining(", ", "[", "]")` | String |
| `counting()`, `summingInt`, `averagingDouble`, `summarizingDouble` | numbers / statistics |
| `minBy`, `maxBy` | Optional |
| `groupingBy(classifier)` | `Map<K, List<T>>` |
| `groupingBy(classifier, downstream)` | e.g. count or sum per group |
| `groupingBy(classifier, TreeMap::new, downstream)` | sorted groups |
| `partitioningBy(predicate)` | `Map<Boolean, List<T>>` |
| `mapping(fn, downstream)`, `filtering`, `flatMapping` | adapt downstream |
| `collectingAndThen(c, finisher)` | post-process |
| `teeing(c1, c2, merger)` (12) | two collectors at once |

## Examples

### Example 1: groupingBy with downstream collectors  ([`Example1.java`](Example1.java))

```java
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

record Employee(String name, String dept, String city, double salary, int age) { }

public class Example1 {
    public static void main(String[] args) {
        List<Employee> staff = List.of(
            new Employee("Anjali", "R&D", "Pune", 92_000, 29), new Employee("Bharat", "Sales", "Delhi", 61_000, 35),
            new Employee("Chhavi", "R&D", "Bengaluru", 1_05_000, 33), new Employee("Dev", "Ops", "Delhi", 48_000, 26),
            new Employee("Ekta", "Sales", "Pune", 70_500, 41), new Employee("Faiz", "R&D", "Pune", 88_000, 27),
            new Employee("Gauri", "Ops", "Bengaluru", 52_500, 30));

        Map<String, List<String>> namesByDept = staff.stream()
            .collect(Collectors.groupingBy(Employee::dept, TreeMap::new, Collectors.mapping(Employee::name, Collectors.toList())));
        System.out.println("names by dept   : " + namesByDept);

        Map<String, Long> countByCity = staff.stream().collect(Collectors.groupingBy(Employee::city, TreeMap::new, Collectors.counting()));
        System.out.println("count by city   : " + countByCity);

        Map<String, Double> avgSalary = staff.stream().collect(Collectors.groupingBy(Employee::dept, TreeMap::new, Collectors.averagingDouble(Employee::salary)));
        avgSalary.forEach((d, s) -> System.out.printf("avg salary %-6s: %,.2f%n", d, s));

        Map<String, String> topEarner = staff.stream().collect(Collectors.groupingBy(Employee::dept, TreeMap::new,
            Collectors.collectingAndThen(Collectors.maxBy((a, b) -> Double.compare(a.salary(), b.salary())), o -> o.map(Employee::name).orElse("-"))));
        System.out.println("top earner      : " + topEarner);

        Map<String, Map<String, Long>> nested = staff.stream().collect(Collectors.groupingBy(Employee::dept, TreeMap::new,
            Collectors.groupingBy(Employee::city, TreeMap::new, Collectors.counting())));
        System.out.println("dept -> city    : " + nested);
    }
}
```

### Example 2: partitioningBy, joining, toMap and summary statistics  ([`Example2.java`](Example2.java))

```java
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

record Reading(String meter, String feeder, double kwh) { }

public class Example2 {
    public static void main(String[] args) {
        List<Reading> readings = List.of(
            new Reading("M1", "F-North", 412.5), new Reading("M2", "F-South", 98.0), new Reading("M3", "F-North", 260.2),
            new Reading("M4", "F-East", 731.9), new Reading("M5", "F-South", 155.4), new Reading("M6", "F-East", 48.3));

        Map<Boolean, List<String>> heavy = readings.stream()
            .collect(Collectors.partitioningBy(r -> r.kwh() > 200, Collectors.mapping(Reading::meter, Collectors.toList())));
        System.out.println("heavy users: " + heavy.get(true) + ", light users: " + heavy.get(false));

        String csv = readings.stream().map(Reading::meter).collect(Collectors.joining(",", "meters=[", "]"));
        System.out.println(csv);

        Map<String, Double> meterToKwh = readings.stream().collect(Collectors.toMap(Reading::meter, Reading::kwh));
        System.out.println("M4 -> " + meterToKwh.get("M4"));

        Map<String, Double> feederTotals = readings.stream()
            .collect(Collectors.toMap(Reading::feeder, Reading::kwh, Double::sum, TreeMap::new));   // merge duplicates
        System.out.println("feeder totals: " + feederTotals);

        DoubleSummaryStatistics st = readings.stream().collect(Collectors.summarizingDouble(Reading::kwh));
        System.out.printf("count %d, min %.1f, max %.1f, avg %.2f, sum %.1f%n", st.getCount(), st.getMin(), st.getMax(), st.getAverage(), st.getSum());

        try {
            readings.stream().collect(Collectors.toMap(Reading::feeder, Reading::kwh));            // duplicate keys!
        } catch (IllegalStateException e) {
            System.out.println("toMap without merge: " + e.getMessage().split(" \\(")[0]);
        }
    }
}
```

### Example 3: teeing and toCollection: two results in one pass  ([`Example3.java`](Example3.java))

```java
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Example3 {
    record Range(double min, double max) { }

    public static void main(String[] args) {
        List<Double> freq = List.of(50.02, 49.97, 50.05, 49.91, 50.00, 50.11, 49.95);
        Range r = freq.stream().collect(Collectors.teeing(
            Collectors.minBy(Double::compare), Collectors.maxBy(Double::compare),
            (mn, mx) -> new Range(mn.orElseThrow(), mx.orElseThrow())));
        System.out.println("frequency range: " + r + ", spread " + String.format("%.2f", r.max() - r.min()) + " Hz");

        double outsideShare = freq.stream().collect(Collectors.teeing(
            Collectors.filtering(f -> Math.abs(f - 50) > 0.05, Collectors.counting()),
            Collectors.counting(),
            (bad, all) -> 100.0 * bad / all));
        System.out.printf("readings outside 50 +/- 0.05 Hz: %.1f%%%n", outsideShare);

        TreeSet<String> sorted = List.of("delta", "alpha", "charlie", "bravo", "alpha").stream()
            .collect(Collectors.toCollection(TreeSet::new));
        System.out.println("toCollection(TreeSet::new): " + sorted);
    }
}
```

## Practice

1. Group students by grade and count them.
2. Partition numbers into primes and non-primes.
3. Build a `Map<Character, List<String>>` of words by first letter.
4. Find the city with the highest total sales using `groupingBy` + `summingDouble`.

---

[⬅ Day 080](../Day-080-The-Stream-API-Creating-Intermediate-and-Terminal-Operations/README.md) · [🏠 Home](../README.md) · [Day 082 ➡](../Day-082-Primitive-Streams-and-Parallel-Streams/README.md)
