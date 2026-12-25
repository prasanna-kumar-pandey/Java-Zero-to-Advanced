# Day 034 · Searching and Sorting Algorithms

_Arrays_

## Searching
| Algorithm | Requirement | Time |
|-----------|-------------|------|
| Linear search | none | O(n) |
| Binary search | sorted | O(log n) |

## Sorting
| Algorithm | Idea | Time | Stable |
|-----------|------|------|--------|
| Bubble | swap neighbours out of order | O(n²) | yes |
| Selection | pick the minimum of the rest | O(n²) | no |
| Insertion | insert each element into the sorted part | O(n²), O(n) if nearly sorted | yes |
| Merge | split, sort halves, merge | O(n log n), extra O(n) memory | yes |
| Quick | partition around a pivot | O(n log n) average, O(n²) worst | no |
| Counting | count small integer values | O(n + k) | yes |

`Arrays.sort` uses **dual-pivot quicksort** for primitives and **TimSort** (merge + insertion, stable) for objects — use the library in real code, but know the algorithms for interviews.

## Examples

### Example 1: Linear and binary search (iterative and recursive)  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static int linear(int[] a, int key) {
        for (int i = 0; i < a.length; i++) if (a[i] == key) return i;
        return -1;
    }

    static int binary(int[] a, int key) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;                 // unsigned shift avoids overflow of lo + hi
            if (a[mid] == key) return mid;
            if (a[mid] < key) lo = mid + 1; else hi = mid - 1;
        }
        return -1;
    }

    static int binaryRec(int[] a, int key, int lo, int hi) {
        if (lo > hi) return -1;
        int mid = (lo + hi) >>> 1;
        if (a[mid] == key) return mid;
        return a[mid] < key ? binaryRec(a, key, mid + 1, hi) : binaryRec(a, key, lo, mid - 1);
    }

    public static void main(String[] args) {
        int[] unsorted = {41, 17, 63, 8, 29, 55};
        int[] sorted = {3, 8, 15, 21, 27, 34, 42, 56, 61, 77, 85, 93};
        System.out.println("linear 29 -> " + linear(unsorted, 29) + ", linear 30 -> " + linear(unsorted, 30));
        System.out.println("binary 61 -> " + binary(sorted, 61) + ", binary 20 -> " + binary(sorted, 20));
        System.out.println("recursive 85 -> " + binaryRec(sorted, 85, 0, sorted.length - 1));
    }
}
```

### Example 2: Bubble, selection and insertion sort  ([`Example2.java`](Example2.java))

```java
import java.util.Arrays;

public class Example2 {
    static void bubble(int[] a) {
        for (int pass = 0; pass < a.length - 1; pass++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - 1 - pass; j++)
                if (a[j] > a[j + 1]) { int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t; swapped = true; }
            if (!swapped) break;
        }
    }

    static void selection(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) if (a[j] < a[min]) min = j;
            int t = a[i]; a[i] = a[min]; a[min] = t;
        }
    }

    static void insertion(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i], j = i - 1;
            while (j >= 0 && a[j] > key) a[j + 1] = a[j--];
            a[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] data = {64, 25, 12, 22, 11, 90, 3};
        int[] a = data.clone(), b = data.clone(), c = data.clone();
        bubble(a); selection(b); insertion(c);
        System.out.println("bubble   : " + Arrays.toString(a));
        System.out.println("selection: " + Arrays.toString(b));
        System.out.println("insertion: " + Arrays.toString(c));
    }
}
```

### Example 3: Merge sort, quick sort and a timing comparison with Arrays.sort  ([`Example3.java`](Example3.java))

```java
import java.util.Arrays;
import java.util.Random;

public class Example3 {
    static void mergeSort(int[] a, int[] tmp, int lo, int hi) {
        if (hi - lo < 1) return;
        int mid = (lo + hi) >>> 1;
        mergeSort(a, tmp, lo, mid);
        mergeSort(a, tmp, mid + 1, hi);
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) tmp[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        while (i <= mid) tmp[k++] = a[i++];
        while (j <= hi) tmp[k++] = a[j++];
        System.arraycopy(tmp, lo, a, lo, hi - lo + 1);
    }

    static void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int pivot = a[(lo + hi) >>> 1], i = lo, j = hi;
        while (i <= j) {                                 // Hoare-style partition
            while (a[i] < pivot) i++;
            while (a[j] > pivot) j--;
            if (i <= j) { int t = a[i]; a[i] = a[j]; a[j] = t; i++; j--; }
        }
        quickSort(a, lo, j);
        quickSort(a, i, hi);
    }

    public static void main(String[] args) {
        int n = 200_000;
        int[] base = new Random(1).ints(n, 0, 1_000_000).toArray();
        int[] a = base.clone(), b = base.clone(), c = base.clone();

        long t0 = System.nanoTime();
        mergeSort(a, new int[n], 0, n - 1);
        long t1 = System.nanoTime();
        quickSort(b, 0, n - 1);
        long t2 = System.nanoTime();
        Arrays.sort(c);
        long t3 = System.nanoTime();
        System.out.printf("merge %d ms, quick %d ms, Arrays.sort %d ms%n", (t1 - t0) / 1_000_000, (t2 - t1) / 1_000_000, (t3 - t2) / 1_000_000);
        System.out.println("all equal: " + (Arrays.equals(a, c) && Arrays.equals(b, c)));
        System.out.println("first five: " + Arrays.toString(Arrays.copyOf(c, 5)));
    }
}
```

## Practice

1. Count comparisons and swaps of the three simple sorts for the same input.
2. Sort an array of strings by length with insertion sort.
3. Find the first and last positions of a repeated key with binary search.
4. Implement counting sort for marks between 0 and 100.

---

[⬅ Day 033](../Day-033-Two-Dimensional-and-Jagged-Arrays/README.md) · [🏠 Home](../README.md) · [Day 035 ➡](../Day-035-Classic-Array-Problems/README.md)
