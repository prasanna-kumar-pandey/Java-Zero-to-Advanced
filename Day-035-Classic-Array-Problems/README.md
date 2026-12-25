# Day 035 · Classic Array Problems

_Arrays_

## Interview favourites
| Problem | Idea |
|---------|------|
| Second largest | track largest and second largest |
| Remove duplicates (sorted) | two pointers |
| Rotate by k | reverse all, reverse parts |
| Maximum subarray sum | **Kadane's algorithm** |
| Pair with sum (sorted) | two pointers from both ends |
| Missing number 1..n | expected sum − actual sum |
| Leaders | scan from the right |
| Prefix sums | answer range-sum queries in O(1) |
| Majority element | Boyer–Moore voting |
| Dutch national flag | sort 0s, 1s and 2s in one pass |

## Examples

### Example 1: Second largest, rotate, and remove duplicates  ([`Example1.java`](Example1.java))

```java
import java.util.Arrays;

public class Example1 {
    static void reverse(int[] a, int i, int j) { while (i < j) { int t = a[i]; a[i++] = a[j]; a[j--] = t; } }

    public static void main(String[] args) {
        int[] a = {12, 35, 1, 10, 34, 35};
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int v : a) {
            if (v > first) { second = first; first = v; }
            else if (v > second && v != first) second = v;
        }
        System.out.println("largest " + first + ", second largest " + second);

        int[] r = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        reverse(r, 0, r.length - 1); reverse(r, 0, k - 1); reverse(r, k, r.length - 1);
        System.out.println("rotated right by 3: " + Arrays.toString(r));

        int[] s = {1, 1, 2, 3, 3, 3, 4, 5, 5};
        int w = 1;
        for (int i = 1; i < s.length; i++) if (s[i] != s[w - 1]) s[w++] = s[i];
        System.out.println("unique: " + Arrays.toString(Arrays.copyOf(s, w)));
    }
}
```

### Example 2: Kadane's algorithm, prefix sums and the Dutch national flag  ([`Example2.java`](Example2.java))

```java
import java.util.Arrays;

public class Example2 {
    public static void main(String[] args) {
        int[] profit = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int best = profit[0], cur = profit[0], start = 0, bestL = 0, bestR = 0;
        for (int i = 1; i < profit.length; i++) {
            if (cur + profit[i] < profit[i]) { cur = profit[i]; start = i; } else cur += profit[i];
            if (cur > best) { best = cur; bestL = start; bestR = i; }
        }
        System.out.println("best streak sum " + best + " from day " + bestL + " to " + bestR);

        int[] kwh = {5, 3, 8, 6, 2, 7, 4, 9};
        int[] pre = new int[kwh.length + 1];
        for (int i = 0; i < kwh.length; i++) pre[i + 1] = pre[i] + kwh[i];
        System.out.println("energy hours 2..5 = " + (pre[6] - pre[2]) + " kWh");

        int[] flags = {2, 0, 1, 2, 1, 0, 0, 2, 1};
        int lo = 0, mid = 0, hi = flags.length - 1;
        while (mid <= hi) {
            if (flags[mid] == 0) { int t = flags[lo]; flags[lo++] = flags[mid]; flags[mid++] = t; }
            else if (flags[mid] == 1) mid++;
            else { int t = flags[hi]; flags[hi--] = flags[mid]; flags[mid] = t; }
        }
        System.out.println("0s, 1s, 2s sorted in one pass: " + Arrays.toString(flags));
    }
}
```

### Example 3: Missing number, majority element and leaders  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        int[] a = {1, 2, 4, 6, 3, 7, 8};
        int n = a.length + 1, sum = 0;
        for (int v : a) sum += v;
        System.out.println("missing number: " + (n * (n + 1) / 2 - sum));

        int[] votes = {2, 2, 1, 1, 2, 2, 3, 2};
        int candidate = 0, count = 0;
        for (int v : votes) {
            if (count == 0) candidate = v;
            count += v == candidate ? 1 : -1;
        }
        System.out.println("majority candidate: " + candidate);

        int[] b = {16, 17, 4, 3, 5, 2};
        StringBuilder leaders = new StringBuilder();
        int maxRight = Integer.MIN_VALUE;
        for (int i = b.length - 1; i >= 0; i--)
            if (b[i] > maxRight) { maxRight = b[i]; leaders.insert(0, b[i] + " "); }
        System.out.println("leaders: " + leaders);
    }
}
```

## Practice

1. Find the equilibrium index of an array.
2. Find the maximum profit from one buy and one sell of a stock.
3. Move all zeros to the end keeping the order of other elements.
4. Find the length of the longest consecutive run of equal elements.

---

[⬅ Day 034](../Day-034-Searching-and-Sorting-Algorithms/README.md) · [🏠 Home](../README.md) · [Day 036 ➡](../Day-036-Command-Line-Arguments/README.md)
