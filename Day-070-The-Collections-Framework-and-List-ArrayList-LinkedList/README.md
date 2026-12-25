# Day 070 · The Collections Framework and List (ArrayList, LinkedList)

_Generics and Collections_

## Overview
```
Iterable
└── Collection
    ├── List      ordered, index, duplicates   ArrayList, LinkedList, (Vector, Stack: legacy)
    ├── Set       no duplicates                HashSet, LinkedHashSet, TreeSet, EnumSet
    └── Queue     FIFO / priority              ArrayDeque, LinkedList, PriorityQueue
        └── Deque double-ended                 ArrayDeque, LinkedList
Map (not a Collection)   key -> value          HashMap, LinkedHashMap, TreeMap, EnumMap, Hashtable
```
Program to interfaces: `List<String> names = new ArrayList<>();`

## List methods
`add(e)`, `add(i, e)`, `get(i)`, `set(i, e)`, `remove(i)` / `remove(obj)`, `size()`, `isEmpty()`, `contains`, `indexOf`, `lastIndexOf`, `subList(from, to)`, `sort(cmp)`, `removeIf(pred)`, `replaceAll(op)`, `forEach`, `toArray`, `clear`, `addAll`, `retainAll`.

## ArrayList vs LinkedList
| Operation | ArrayList (dynamic array) | LinkedList (doubly linked) |
|-----------|---------------------------|----------------------------|
| `get(i)` | O(1) | O(n) |
| add at end | O(1) amortised | O(1) |
| insert/remove in the middle | O(n) shift | O(1) once at the node (finding it is O(n)) |
| memory | compact | extra links per element |

In practice **ArrayList is almost always the right choice**; use `ArrayDeque` for queues/stacks.

## Examples

### Example 1: ArrayList: all the common operations  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>(List.of("Delhi", "Ambala", "Karnal"));
        cities.add("Panipat");
        cities.add(1, "Sonipat");
        System.out.println("list: " + cities + ", size " + cities.size());
        System.out.println("get(2): " + cities.get(2) + ", indexOf(Karnal): " + cities.indexOf("Karnal") + ", contains Agra? " + cities.contains("Agra"));
        cities.set(0, "New Delhi");
        cities.remove("Ambala");
        System.out.println("after set and remove: " + cities);
        cities.addAll(List.of("Kurukshetra", "Kaithal", "Jind"));
        cities.removeIf(c -> c.startsWith("K") && c.length() > 6);
        System.out.println("removeIf long K-names: " + cities);
        cities.replaceAll(String::toUpperCase);
        cities.sort(null);
        System.out.println("upper + sorted: " + cities);
        List<String> firstTwo = cities.subList(0, 2);
        System.out.println("subList(0,2): " + firstTwo);
        String[] arr = cities.toArray(new String[0]);
        System.out.println("as array length " + arr.length + ", isEmpty " + cities.isEmpty());
    }
}
```

### Example 2: ArrayList vs LinkedList performance  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Example2 {
    static long timeMs(Runnable r) {
        long t = System.nanoTime();
        r.run();
        return (System.nanoTime() - t) / 1_000_000;
    }

    public static void main(String[] args) {
        int n = 30_000;
        List<Integer> array = new ArrayList<>(), linked = new LinkedList<>();
        for (int i = 0; i < n; i++) { array.add(i); linked.add(i); }

        long arrGet = timeMs(() -> { long s = 0; for (int i = 0; i < n; i++) s += array.get(i); });
        long linGet = timeMs(() -> { long s = 0; for (int i = 0; i < n; i += 10) s += linked.get(i); });   // only 1/10 of the gets!
        System.out.println("random get: ArrayList " + arrGet + " ms, LinkedList (10% of the gets) " + linGet + " ms");

        LinkedList<Integer> ll = new LinkedList<>(linked);
        long linFront = timeMs(() -> { for (int i = 0; i < n; i++) ll.addFirst(i); });
        List<Integer> al = new ArrayList<>(array);
        long arrFront = timeMs(() -> { for (int i = 0; i < n; i++) al.add(0, i); });
        System.out.println("add at front: LinkedList " + linFront + " ms, ArrayList " + arrFront + " ms");
        System.out.println("sizes " + ll.size() + " " + al.size());
    }
}
```

### Example 3: A to-do list with List operations  ([`Example3.java`](Example3.java))

```java
import java.util.ArrayList;
import java.util.List;

record Task(String title, int priority, boolean done) {
    Task complete() { return new Task(title, priority, true); }
}

public class Example3 {
    public static void main(String[] args) {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("Finish micro-grid assignment", 1, false));
        tasks.add(new Task("Buy multimeter", 3, false));
        tasks.add(new Task("Revise Java collections", 2, false));
        tasks.add(new Task("Call hostel warden", 3, false));

        tasks.set(1, tasks.get(1).complete());
        tasks.sort((a, b) -> a.priority() - b.priority());
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            System.out.printf("%d. [%s] P%d %s%n", i + 1, t.done() ? "x" : " ", t.priority(), t.title());
        }
        tasks.removeIf(Task::done);
        System.out.println("pending: " + tasks.size() + ", top priority: " + tasks.get(0).title());
    }
}
```

## Practice

1. Store student names in an ArrayList, sort them and remove duplicates.
2. Merge two sorted lists into a new sorted list.
3. Rotate a list by k positions using `Collections.rotate` and by hand.
4. When would LinkedList beat ArrayList in practice?

---

[⬅ Day 069](../Day-069-Bounded-Types-and-Wildcards/README.md) · [🏠 Home](../README.md) · [Day 071 ➡](../Day-071-Set-HashSet-LinkedHashSet-and-TreeSet/README.md)
