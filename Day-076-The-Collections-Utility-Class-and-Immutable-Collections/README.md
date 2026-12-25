# Day 076 · The Collections Utility Class and Immutable Collections

_Generics and Collections_

## java.util.Collections
| Method | Purpose |
|--------|---------|
| `sort`, `reverse`, `shuffle(list, rnd)`, `swap`, `rotate` | reorder |
| `max`, `min` (with optional Comparator) | extremes |
| `frequency(c, x)`, `disjoint(a, b)` | counting, no common element |
| `binarySearch(sortedList, key)` | search |
| `nCopies(n, x)`, `fill(list, x)` | repeated values |
| `unmodifiableList/Set/Map` | read-only **view** |
| `synchronizedList/Map` | thread-safe wrapper |
| `emptyList()`, `singletonList(x)` | tiny lists |

## Immutable collections (Java 9+)
```java
List.of(1, 2, 3);  Set.of("a", "b");  Map.of("k1", 1, "k2", 2);  Map.entry(k, v);  Map.ofEntries(...)
List.copyOf(other)
```
- Truly unmodifiable (`add` → `UnsupportedOperationException`), no `null` elements, `Set.of`/`Map.of` reject duplicates.
- `unmodifiableList` is only a **view**: changes to the backing list show through. `List.copyOf` is an independent copy.
- `Arrays.asList` is fixed-size but `set` works; `stream.toList()` (16) is unmodifiable.

## Examples

### Example 1: Collections utility methods  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Example1 {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(List.of(5, 3, 9, 1, 7, 3, 3));
        System.out.println("max " + Collections.max(nums) + ", min " + Collections.min(nums) + ", frequency(3) " + Collections.frequency(nums, 3));
        Collections.sort(nums);
        System.out.println("sorted " + nums + ", binarySearch(7) " + Collections.binarySearch(nums, 7));
        Collections.reverse(nums);
        System.out.println("reversed " + nums);
        Collections.rotate(nums, 2);
        System.out.println("rotated by 2 " + nums);
        Collections.swap(nums, 0, 2);
        System.out.println("swap(0, 2) " + nums);
        Collections.shuffle(nums, new Random(42));
        System.out.println("shuffled (seed 42) " + nums);
        System.out.println("nCopies " + Collections.nCopies(4, "--") + ", disjoint " + Collections.disjoint(List.of(1, 2), List.of(3, 4)));
    }
}
```

### Example 2: Immutable vs unmodifiable view vs fixed-size list  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Example2 {
    static void tryAdd(String label, List<String> list) {
        try { list.add("new"); System.out.println(label + ": add worked -> " + list); }
        catch (UnsupportedOperationException e) { System.out.println(label + ": add NOT allowed"); }
    }

    public static void main(String[] args) {
        List<String> backing = new ArrayList<>(List.of("a", "b"));
        List<String> view = Collections.unmodifiableList(backing);
        List<String> copy = List.copyOf(backing);
        List<String> fixed = Arrays.asList("x", "y");

        tryAdd("List.of        ", List.of("a"));
        tryAdd("unmodifiable   ", view);
        tryAdd("Arrays.asList  ", fixed);
        fixed.set(0, "X");
        System.out.println("Arrays.asList set works: " + fixed);

        backing.add("c");
        System.out.println("view sees backing change: " + view + ", copy does not: " + copy);

        try { List.of("a", null); } catch (NullPointerException e) { System.out.println("List.of rejects null"); }
        try { Map.of("k", 1, "k", 2); } catch (IllegalArgumentException e) { System.out.println("Map.of rejects duplicate keys"); }
        Map<String, Integer> m = Map.ofEntries(Map.entry("R", 1), Map.entry("Y", 2), Map.entry("B", 3));
        System.out.println("Map.ofEntries size " + m.size());
    }
}
```

### Example 3: Choosing the right collection: a quick benchmark of contains()  ([`Example3.java`](Example3.java))

```java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Example3 {
    public static void main(String[] args) {
        int n = 20_000;
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) list.add(i * 3);
        Set<Integer> hash = new HashSet<>(list), tree = new TreeSet<>(list);

        long t0 = System.nanoTime();
        int found = 0;
        for (int i = 0; i < n; i++) if (list.contains(i)) found++;       // O(n) each
        long t1 = System.nanoTime();
        for (int i = 0; i < n; i++) if (hash.contains(i)) found++;       // O(1)
        long t2 = System.nanoTime();
        for (int i = 0; i < n; i++) if (tree.contains(i)) found++;       // O(log n)
        long t3 = System.nanoTime();
        System.out.println("found total " + found);
        System.out.println("HashSet faster than ArrayList: " + ((t2 - t1) < (t1 - t0)) + ", TreeSet faster than ArrayList: " + ((t3 - t2) < (t1 - t0)));
        System.out.println("""
                Rules of thumb:
                  need order + index      -> ArrayList
                  fast 'contains', unique -> HashSet (LinkedHashSet to keep order)
                  sorted unique           -> TreeSet
                  key lookup              -> HashMap (TreeMap if sorted keys needed)
                  FIFO / stack            -> ArrayDeque
                  always smallest first   -> PriorityQueue""");
    }
}
```

## Practice

1. Shuffle a deck of 52 cards and deal 4 hands of 13.
2. Return an unmodifiable view of a class's internal list from a getter.
3. Check whether two lists have no common elements.
4. Which collection would you use for: undo history, unique visitors, leaderboard, dictionary?

---

[⬅ Day 075](../Day-075-Comparable-and-Comparator/README.md) · [🏠 Home](../README.md) · [Day 077 ➡](../Day-077-Practice-Day-Collections-Problems/README.md)
