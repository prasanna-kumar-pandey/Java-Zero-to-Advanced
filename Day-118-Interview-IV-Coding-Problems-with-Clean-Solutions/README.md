# Day 118 · Interview IV: Coding Problems with Clean Solutions

_Interview Preparation_

## Problems in this lesson
| Problem | Technique | Time |
|---------|-----------|------|
| Reverse a linked list | iterate with three pointers | O(n) |
| Detect a cycle / find the middle | Floyd's slow and fast pointers | O(n) |
| Merge overlapping intervals | sort by start, then sweep | O(n log n) |
| k-th largest element | min-heap of size k / quickselect | O(n log k) |
| Longest palindromic substring | expand around each centre | O(n²) |
| String to integer (atoi) | careful parsing with overflow checks | O(n) |
| Binary search on the answer | minimum capacity to finish in D days | O(n log S) |
| Matrix: set zeroes, search a sorted matrix | in-place markers / staircase search | O(mn) / O(m+n) |

## Interview routine
1. Repeat the problem and ask about edge cases.
2. Explain a brute force, then improve.
3. Code cleanly with good names.
4. Test with normal, edge and tricky inputs aloud.
5. State time and space complexity.

## Examples

### Example 1: Linked list problems: reverse, middle and cycle detection  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static final class Node {
        int val;
        Node next;
        Node(int v) { val = v; }
    }

    static Node build(int... vals) {
        Node dummy = new Node(0), cur = dummy;
        for (int v : vals) { cur.next = new Node(v); cur = cur.next; }
        return dummy.next;
    }

    static String show(Node h) {
        StringBuilder sb = new StringBuilder();
        for (Node n = h; n != null; n = n.next) sb.append(n.val).append(n.next != null ? " -> " : "");
        return sb.toString();
    }

    static Node reverse(Node head) {
        Node prev = null, cur = head;
        while (cur != null) { Node next = cur.next; cur.next = prev; prev = cur; cur = next; }
        return prev;
    }

    static Node middle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        return slow;
    }

    static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Node list = build(1, 2, 3, 4, 5, 6, 7);
        System.out.println("list     : " + show(list));
        System.out.println("middle   : " + middle(list).val);
        Node rev = reverse(list);
        System.out.println("reversed : " + show(rev));
        System.out.println("cycle?   : " + hasCycle(rev));
        Node c = build(1, 2, 3, 4);
        c.next.next.next.next = c.next;                 // 4 -> 2 creates a cycle
        System.out.println("after linking 4 -> 2, cycle? " + hasCycle(c));
    }
}
```

### Example 2: Intervals, k-th largest and longest palindromic substring  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Example2 {
    static List<int[]> merge(int[][] intervals) {
        int[][] a = intervals.clone();
        Arrays.sort(a, Comparator.comparingInt(x -> x[0]));
        List<int[]> out = new ArrayList<>();
        for (int[] cur : a) {
            if (out.isEmpty() || out.get(out.size() - 1)[1] < cur[0]) out.add(cur.clone());
            else out.get(out.size() - 1)[1] = Math.max(out.get(out.size() - 1)[1], cur[1]);
        }
        return out;
    }

    static int kthLargest(int[] a, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int x : a) { heap.offer(x); if (heap.size() > k) heap.poll(); }
        return heap.peek();
    }

    static String longestPalindrome(String s) {
        int bestL = 0, bestR = 0;
        for (int c = 0; c < s.length(); c++) {
            for (int[] lr : new int[][] {{c, c}, {c, c + 1}}) {          // odd and even centres
                int l = lr[0], r = lr[1];
                while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) { l--; r++; }
                if (r - l - 1 > bestR - bestL) { bestL = l + 1; bestR = r; }
            }
        }
        return s.substring(bestL, bestR);
    }

    public static void main(String[] args) {
        int[][] shutdowns = {{9, 11}, {1, 3}, {2, 6}, {8, 10}, {15, 18}, {17, 20}};
        System.out.println("merged outage windows: " + merge(shutdowns).stream().map(Arrays::toString).toList());
        int[] loads = {42, 87, 15, 66, 93, 28, 71, 55};
        System.out.println("3rd largest load: " + kthLargest(loads, 3));
        for (String s : new String[] {"babad", "forgeeksskeegfor", "malayalam is a palindrome", "ab"})
            System.out.println("longest palindrome in \"" + s + "\": \"" + longestPalindrome(s) + "\"");
    }
}
```

### Example 3: atoi with overflow handling and binary search on the answer  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    static int atoi(String s) {
        int i = 0, n = s.length(), sign = 1;
        long result = 0;
        while (i < n && s.charAt(i) == ' ') i++;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) sign = s.charAt(i++) == '-' ? -1 : 1;
        while (i < n && Character.isDigit(s.charAt(i))) {
            result = result * 10 + (s.charAt(i++) - '0');
            if (sign * result > Integer.MAX_VALUE) return Integer.MAX_VALUE;   // clamp instead of overflowing
            if (sign * result < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        }
        return (int) (sign * result);
    }

    static boolean canShip(int[] weights, int days, int capacity) {
        int used = 1, load = 0;
        for (int w : weights) {
            if (load + w > capacity) { used++; load = 0; }
            load += w;
        }
        return used <= days;
    }

    static int minCapacity(int[] weights, int days) {
        int lo = 0, hi = 0;
        for (int w : weights) { lo = Math.max(lo, w); hi += w; }
        while (lo < hi) {                                     // binary search on the answer
            int mid = (lo + hi) >>> 1;
            if (canShip(weights, days, mid)) hi = mid; else lo = mid + 1;
        }
        return lo;
    }

    public static void main(String[] args) {
        for (String s : new String[] {"42", "   -042", "1337c0d3", "words 987", "-91283472332", "+2147483647", ""})
            System.out.printf("atoi(\"%s\") = %d%n", s, atoi(s));
        int[] transformerTonnes = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("smallest truck capacity to move all transformers in 5 trips: " + minCapacity(transformerTonnes, 5) + " t");
    }
}
```

## Practice

1. Reverse a linked list recursively.
2. Find the intersection point of two linked lists.
3. Insert a new interval into a sorted list of non-overlapping intervals.
4. Find the minimum in a rotated sorted array with binary search.

---

[⬅ Day 117](../Day-117-Interview-III-Java-8-Streams-and-Collections-Questions/README.md) · [🏠 Home](../README.md)
