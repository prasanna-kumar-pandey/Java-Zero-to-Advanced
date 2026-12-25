# Day 071 · Set: HashSet, LinkedHashSet and TreeSet

_Generics and Collections_

## Set = no duplicates
| Implementation | Order | Speed | Null |
|----------------|-------|-------|------|
| `HashSet` | none (hash order) | O(1) | one null |
| `LinkedHashSet` | insertion order | O(1) | one null |
| `TreeSet` | **sorted** (natural or Comparator) | O(log n) | no |

Duplicates are detected with `equals` + `hashCode` (Hash sets) or `compareTo` (TreeSet).

## Set algebra
```java
a.addAll(b);      // union
a.retainAll(b);   // intersection
a.removeAll(b);   // difference
a.containsAll(b); // subset test
```

## TreeSet as a NavigableSet
`first()`, `last()`, `floor(x)` (≤x), `ceiling(x)` (≥x), `lower`, `higher`, `headSet`, `tailSet`, `subSet`, `descendingSet()`, `pollFirst()`.

## Examples

### Example 1: The three Set implementations side by side  ([`Example1.java`](Example1.java))

```java
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Example1 {
    public static void main(String[] args) {
        List<String> visits = List.of("Shimla", "Agra", "Jaipur", "Agra", "Goa", "Shimla", "Amritsar");
        Set<String> hash = new HashSet<>(visits);
        Set<String> linked = new LinkedHashSet<>(visits);
        Set<String> tree = new TreeSet<>(visits);
        System.out.println("input        : " + visits);
        System.out.println("HashSet      : size " + hash.size() + " (no guaranteed order)");
        System.out.println("LinkedHashSet: " + linked + " (insertion order)");
        System.out.println("TreeSet      : " + tree + " (sorted)");
        System.out.println("add Goa again returns " + hash.add("Goa") + ", add Leh returns " + hash.add("Leh"));
    }
}
```

### Example 2: Set algebra: common and unique subjects  ([`Example2.java`](Example2.java))

```java
import java.util.Set;
import java.util.TreeSet;

public class Example2 {
    public static void main(String[] args) {
        Set<String> ee = Set.of("Maths", "Circuits", "Machines", "Power Systems", "Java");
        Set<String> cs = Set.of("Maths", "Data Structures", "Java", "DBMS", "Networks");

        Set<String> union = new TreeSet<>(ee);
        union.addAll(cs);
        Set<String> common = new TreeSet<>(ee);
        common.retainAll(cs);
        Set<String> onlyEe = new TreeSet<>(ee);
        onlyEe.removeAll(cs);
        Set<String> symmetric = new TreeSet<>(union);
        symmetric.removeAll(common);

        System.out.println("union     : " + union);
        System.out.println("common    : " + common);
        System.out.println("only EE   : " + onlyEe);
        System.out.println("symmetric : " + symmetric);
        System.out.println("common is a subset of EE? " + ee.containsAll(common));
    }
}
```

### Example 3: TreeSet navigation: nearest standard ratings  ([`Example3.java`](Example3.java))

```java
import java.util.TreeSet;

public class Example3 {
    public static void main(String[] args) {
        TreeSet<Integer> mcbRatings = new TreeSet<>(java.util.List.of(6, 10, 16, 20, 25, 32, 40, 50, 63));
        int[] loads = {7, 18, 32, 45, 70};
        for (int load : loads) {
            Integer pick = mcbRatings.ceiling(load);                 // smallest rating >= load
            System.out.println("load " + load + " A -> MCB " + (pick == null ? "none (use MCCB)" : pick + " A") + ", next lower " + mcbRatings.lower(load));
        }
        System.out.println("first " + mcbRatings.first() + ", last " + mcbRatings.last());
        System.out.println("headSet(<20) " + mcbRatings.headSet(20) + ", tailSet(>=40) " + mcbRatings.tailSet(40));
        System.out.println("subSet[10,32) " + mcbRatings.subSet(10, 32) + ", descending " + mcbRatings.descendingSet());
    }
}
```

## Practice

1. Find the duplicate elements of an array using a HashSet.
2. Count the unique words in a paragraph, case-insensitively.
3. Use a TreeSet to print the 3 highest distinct scores.
4. What happens when you add objects without `equals`/`hashCode` to a HashSet?

---

[⬅ Day 070](../Day-070-The-Collections-Framework-and-List-ArrayList-LinkedList/README.md) · [🏠 Home](../README.md) · [Day 072 ➡](../Day-072-Map-HashMap-LinkedHashMap-and-TreeMap/README.md)
