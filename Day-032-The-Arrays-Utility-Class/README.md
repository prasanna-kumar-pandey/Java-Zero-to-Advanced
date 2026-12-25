# Day 032 · The Arrays Utility Class

_Arrays_

## java.util.Arrays: ready-made array operations
| Method | Does |
|--------|------|
| `Arrays.toString(a)` / `deepToString(m)` | readable text of 1D / multi-dimensional arrays |
| `Arrays.sort(a)` / `sort(a, from, to)` | sort (dual-pivot quicksort for primitives, stable TimSort for objects) |
| `Arrays.sort(objs, comparator)` | sort objects in any order |
| `Arrays.binarySearch(a, key)` | search a sorted array (negative result = not found: −(insertion point) − 1) |
| `Arrays.fill(a, v)` | set every element |
| `Arrays.copyOf`, `copyOfRange` | copies |
| `Arrays.equals`, `deepEquals`, `compare`, `mismatch` | comparison |
| `Arrays.asList(...)` | fixed-size List view of an array |
| `Arrays.stream(a)` | a stream (sum, average, max, filter…) |
| `Arrays.setAll(a, i -> ...)` | fill from the index |
| `Arrays.hashCode` | hash of the contents |
| `System.arraycopy(src, sPos, dst, dPos, len)` | fast low-level copy |

## Examples

### Example 1: Sorting, searching and filling  ([`Example1.java`](Example1.java))

```java
import java.util.Arrays;

public class Example1 {
    public static void main(String[] args) {
        int[] a = {42, 7, 19, 88, 3, 56, 19};
        Arrays.sort(a);
        System.out.println("sorted       : " + Arrays.toString(a));
        System.out.println("search 56    : index " + Arrays.binarySearch(a, 56));
        int r = Arrays.binarySearch(a, 50);
        System.out.println("search 50    : " + r + " -> would be inserted at " + (-r - 1));

        String[] cities = {"Panipat", "Ambala", "Karnal", "Kurukshetra"};
        Arrays.sort(cities);
        System.out.println("cities       : " + Arrays.toString(cities));
        Arrays.sort(cities, (x, y) -> y.length() - x.length());
        System.out.println("by length    : " + Arrays.toString(cities));

        double[] slots = new double[6];
        Arrays.fill(slots, 1.5);
        Arrays.fill(slots, 2, 4, 9.9);
        System.out.println("fill         : " + Arrays.toString(slots));

        int[] squares = new int[8];
        Arrays.setAll(squares, i -> i * i);
        System.out.println("setAll       : " + Arrays.toString(squares));
    }
}
```

### Example 2: Comparing arrays, asList and streams  ([`Example2.java`](Example2.java))

```java
import java.util.Arrays;
import java.util.List;

public class Example2 {
    public static void main(String[] args) {
        int[] x = {1, 2, 3}, y = {1, 2, 3}, z = {1, 2, 4};
        System.out.println("x == y          : " + (x == y));
        System.out.println("equals(x, y)    : " + Arrays.equals(x, y));
        System.out.println("compare(x, z)   : " + Arrays.compare(x, z) + ", mismatch at " + Arrays.mismatch(x, z));

        int[][] m1 = {{1, 2}, {3, 4}}, m2 = {{1, 2}, {3, 4}};
        System.out.println("deepEquals      : " + Arrays.deepEquals(m1, m2) + ", deepToString " + Arrays.deepToString(m1));

        List<String> phases = Arrays.asList("R", "Y", "B");
        System.out.println("asList          : " + phases + " (fixed size: set allowed, add not)");

        int[] marks = {72, 88, 95, 61, 79};
        System.out.println("stream sum      : " + Arrays.stream(marks).sum());
        System.out.println("stream average  : " + Arrays.stream(marks).average().orElse(0));
        System.out.println("stream max      : " + Arrays.stream(marks).max().getAsInt());
        System.out.println("count >= 75     : " + Arrays.stream(marks).filter(m -> m >= 75).count());
    }
}
```

### Example 3: System.arraycopy for inserting and deleting  ([`Example3.java`](Example3.java))

```java
import java.util.Arrays;

public class Example3 {
    public static void main(String[] args) {
        int[] data = new int[10];
        int size = 0;
        for (int v : new int[] {10, 20, 30, 40, 50}) data[size++] = v;

        int pos = 2, value = 25;                                  // insert 25 at index 2
        System.arraycopy(data, pos, data, pos + 1, size - pos);   // shift right (handles overlap)
        data[pos] = value;
        size++;
        System.out.println("after insert: " + Arrays.toString(Arrays.copyOf(data, size)));

        pos = 0;                                                  // delete index 0
        System.arraycopy(data, pos + 1, data, pos, size - pos - 1);
        size--;
        System.out.println("after delete: " + Arrays.toString(Arrays.copyOf(data, size)));
    }
}
```

## Practice

1. Sort an array of names in reverse alphabetical order.
2. Use `binarySearch` to check whether a roll number exists in a sorted array.
3. Use `Arrays.stream` to find how many readings are above the average.
4. Merge two sorted arrays with `System.arraycopy` and `Arrays.sort`.

---

[⬅ Day 031](../Day-031-Arrays-Creating-Accessing-and-Iterating/README.md) · [🏠 Home](../README.md) · [Day 033 ➡](../Day-033-Two-Dimensional-and-Jagged-Arrays/README.md)
