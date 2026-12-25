# Day 072 · Map: HashMap, LinkedHashMap and TreeMap

_Generics and Collections_

## Key → value
| Implementation | Order | Speed |
|----------------|-------|-------|
| `HashMap` | none | O(1) average |
| `LinkedHashMap` | insertion (or access order → LRU caches) | O(1) |
| `TreeMap` | sorted by key | O(log n) |

Keys are unique (`equals`/`hashCode`); `put` on an existing key replaces the value.

## Essential methods
`put`, `get`, `getOrDefault`, `containsKey`, `containsValue`, `remove`, `size`, `keySet()`, `values()`, `entrySet()`, `putIfAbsent`, `computeIfAbsent(k, k -> new ArrayList<>())`, `merge(k, 1, Integer::sum)`, `compute`, `replaceAll`, `forEach((k, v) -> ...)`.

## Iterating
```java
for (Map.Entry<String, Integer> e : map.entrySet()) e.getKey(), e.getValue()
map.forEach((k, v) -> ...);
```

## How HashMap works
An array of **buckets**; `hashCode()` picks the bucket, `equals()` finds the key in the bucket. Collisions are stored as a linked list, turned into a balanced tree when a bucket gets large (Java 8). The table doubles when the size exceeds capacity × load factor (0.75).

## Examples

### Example 1: Word frequency with merge and a sorted result  ([`Example1.java`](Example1.java))

```java
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Example1 {
    public static void main(String[] args) {
        String text = "the grid supplies power and the micro grid supplies power when the main grid fails";
        Map<String, Integer> freq = new HashMap<>();
        for (String w : text.split("\\s+")) freq.merge(w, 1, Integer::sum);     // add 1 or start at 1

        System.out.println("count of 'grid': " + freq.get("grid") + ", 'solar': " + freq.getOrDefault("solar", 0));
        System.out.println("sorted by word: " + new TreeMap<>(freq));

        freq.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
            .limit(3)
            .forEach(e -> System.out.println("  " + e.getKey() + " = " + e.getValue()));
    }
}
```

### Example 2: Grouping with computeIfAbsent and iterating entries  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Example2 {
    public static void main(String[] args) {
        String[][] students = {{"Aarav", "EE"}, {"Bhumi", "CS"}, {"Chirag", "EE"}, {"Disha", "ME"}, {"Esha", "CS"}, {"Farhan", "EE"}};
        Map<String, List<String>> byBranch = new LinkedHashMap<>();
        for (String[] s : students) byBranch.computeIfAbsent(s[1], k -> new ArrayList<>()).add(s[0]);

        for (Map.Entry<String, List<String>> e : byBranch.entrySet())
            System.out.println(e.getKey() + " (" + e.getValue().size() + "): " + e.getValue());

        Map<String, Integer> seats = new LinkedHashMap<>(Map.of("EE", 60));
        seats.putIfAbsent("EE", 999);                         // keeps 60
        seats.putIfAbsent("CS", 120);
        seats.compute("EE", (k, v) -> v == null ? 1 : v + 10);
        seats.forEach((branch, n) -> System.out.println("seats " + branch + " = " + n));
        System.out.println("keys " + seats.keySet() + ", values " + seats.values() + ", containsValue(120) " + seats.containsValue(120));
    }
}
```

### Example 3: TreeMap as a sorted map: tariff slabs and time series  ([`Example3.java`](Example3.java))

```java
import java.util.Map;
import java.util.TreeMap;

public class Example3 {
    public static void main(String[] args) {
        TreeMap<Integer, Double> slabs = new TreeMap<>();     // units from -> rate
        slabs.put(0, 3.0);
        slabs.put(101, 5.5);
        slabs.put(301, 7.8);
        slabs.put(501, 9.2);
        for (int units : new int[] {50, 150, 400, 900})
            System.out.println(units + " units fall in slab starting at " + slabs.floorKey(units) + " (rate " + slabs.floorEntry(units).getValue() + ")");

        TreeMap<String, Double> load = new TreeMap<>(Map.of("08:00", 42.0, "10:00", 55.5, "12:00", 61.2, "14:00", 58.0, "18:00", 71.4, "22:00", 39.9));
        System.out.println("peak window 10:00-14:00 " + load.subMap("10:00", true, "14:00", true));
        System.out.println("first " + load.firstEntry() + ", last " + load.lastEntry() + ", after 15:00 " + load.higherKey("15:00"));
        System.out.println("descending keys " + load.descendingKeySet());
    }
}
```

## Practice

1. Count the frequency of each character in a string with a `TreeMap`.
2. Build a phone book `Map<String, List<String>>` (one name, many numbers).
3. Invert a map from student → branch into branch → students.
4. Find the key with the maximum value in a map.

---

[⬅ Day 071](../Day-071-Set-HashSet-LinkedHashSet-and-TreeSet/README.md) · [🏠 Home](../README.md) · [Day 073 ➡](../Day-073-Queue-Deque-Stack-and-PriorityQueue/README.md)
