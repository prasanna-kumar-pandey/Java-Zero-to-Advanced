# Day 077 · Practice Day: Collections Problems

_Generics and Collections_

## Classic collection problems
- **Two-sum** with a HashMap in O(n)
- **Group anagrams** with a `Map<String, List<String>>`
- **LRU cache** in 10 lines with `LinkedHashMap(accessOrder = true)` and `removeEldestEntry`
- **Graph** as `Map<String, List<String>>` with **BFS** (queue) for shortest path in hops
- **Sliding window maximum** with a Deque

## Examples

### Example 1: Two-sum and group anagrams  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Example1 {
    static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> seen = new HashMap<>();            // value -> index
        for (int i = 0; i < a.length; i++) {
            Integer j = seen.get(target - a[i]);
            if (j != null) return new int[] {j, i};
            seen.put(a[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        int[] prices = {120, 450, 300, 75, 980, 525};
        System.out.println("two items costing 600: indexes " + Arrays.toString(twoSum(prices, 600)));

        String[] words = {"listen", "silent", "enlist", "google", "gogole", "cat", "act", "tac", "dog"};
        Map<String, List<String>> groups = new TreeMap<>();
        for (String w : words) {
            char[] c = w.toCharArray();
            Arrays.sort(c);
            groups.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(w);
        }
        groups.values().forEach(System.out::println);
    }
}
```

### Example 2: An LRU cache with LinkedHashMap  ([`Example2.java`](Example2.java))

```java
import java.util.LinkedHashMap;
import java.util.Map;

class LruCache<K, V> extends LinkedHashMap<K, V> {
    private static final long serialVersionUID = 1L;
    private final int capacity;

    LruCache(int capacity) {
        super(16, 0.75f, true);                 // accessOrder = true: get() moves an entry to the end
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) { return size() > capacity; }
}

public class Example2 {
    public static void main(String[] args) {
        LruCache<String, String> cache = new LruCache<>(3);
        cache.put("/home", "<home page>");
        cache.put("/courses", "<courses>");
        cache.put("/java", "<java notes>");
        cache.get("/home");                     // /home becomes most recently used
        cache.put("/python", "<python notes>"); // evicts the least recently used: /courses
        System.out.println("cache order (LRU -> MRU): " + cache.keySet());
        System.out.println("has /courses? " + cache.containsKey("/courses"));
    }
}
```

### Example 3: A graph with BFS: fewest hops between substations  ([`Example3.java`](Example3.java))

```java
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Example3 {
    static final Map<String, List<String>> graph = new HashMap<>();

    static void connect(String a, String b) {
        graph.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
        graph.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
    }

    static List<String> shortestPath(String from, String to) {
        Map<String, String> parent = new HashMap<>();
        Queue<String> q = new ArrayDeque<>(List.of(from));
        parent.put(from, null);
        while (!q.isEmpty()) {
            String cur = q.poll();
            if (cur.equals(to)) break;
            for (String next : graph.getOrDefault(cur, List.of()))
                if (!parent.containsKey(next)) { parent.put(next, cur); q.offer(next); }
        }
        if (!parent.containsKey(to)) return List.of();
        List<String> path = new ArrayList<>();
        for (String at = to; at != null; at = parent.get(at)) path.add(at);
        Collections.reverse(path);
        return path;
    }

    public static void main(String[] args) {
        connect("Panipat", "Karnal");
        connect("Karnal", "Kurukshetra");
        connect("Kurukshetra", "Ambala");
        connect("Panipat", "Jind");
        connect("Jind", "Kaithal");
        connect("Kaithal", "Kurukshetra");
        connect("Ambala", "Yamunanagar");
        System.out.println("Panipat -> Yamunanagar: " + shortestPath("Panipat", "Yamunanagar"));
        System.out.println("Jind -> Ambala: " + shortestPath("Jind", "Ambala"));
        System.out.println("Jind -> Shimla: " + shortestPath("Jind", "Shimla"));
    }
}
```

## Practice

1. Find the first repeating element in an array with a HashSet.
2. Implement the sliding-window maximum with an ArrayDeque.
3. Detect a cycle in a directed graph stored as a `Map<String, List<String>>`.
4. Find the top 3 most frequent words in a text with a PriorityQueue.

---

[⬅ Day 076](../Day-076-The-Collections-Utility-Class-and-Immutable-Collections/README.md) · [🏠 Home](../README.md) · [Day 078 ➡](../Day-078-Lambda-Expressions/README.md)
