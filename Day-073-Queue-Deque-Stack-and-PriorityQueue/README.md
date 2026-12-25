# Day 073 · Queue, Deque, Stack and PriorityQueue

_Generics and Collections_

## Queue (FIFO)
| Throws exception | Returns special value |
|------------------|-----------------------|
| `add(e)` | `offer(e)` → false |
| `remove()` | `poll()` → null |
| `element()` | `peek()` → null |

## Deque (double-ended): stack and queue in one
`addFirst/addLast`, `offerFirst/offerLast`, `pollFirst/pollLast`, `peekFirst/peekLast`, and the stack methods `push`, `pop`, `peek`.
**`ArrayDeque` is the recommended stack and queue** (faster than `Stack` and `LinkedList`; `Stack` is legacy and synchronized).

## PriorityQueue
A **binary heap**: `poll()` always returns the smallest element (natural order or a Comparator). `offer`/`poll` O(log n), `peek` O(1). Iterating does **not** give sorted order. For a max-heap: `new PriorityQueue<>(Comparator.reverseOrder())`.

Uses: scheduling, Dijkstra's shortest path, top-K problems, merging sorted lists, event simulation.

## Examples

### Example 1: Queue for a ticket counter and Deque as a stack  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class Example1 {
    public static void main(String[] args) {
        Queue<String> counter = new ArrayDeque<>();
        for (String p : new String[] {"Gita", "Harsh", "Ira", "Jai"}) counter.offer(p);
        System.out.println("queue " + counter + ", next is " + counter.peek());
        while (!counter.isEmpty()) System.out.println("  serving " + counter.poll() + ", waiting " + counter.size());
        System.out.println("poll on empty queue: " + counter.poll());

        Deque<String> history = new ArrayDeque<>();                 // browser back button
        for (String page : new String[] {"home", "courses", "java", "collections"}) history.push(page);
        System.out.println("history (top first) " + history);
        System.out.println("back from " + history.pop() + " to " + history.peek());

        Deque<Integer> d = new ArrayDeque<>();
        d.offerFirst(2); d.offerFirst(1); d.offerLast(3); d.offerLast(4);
        System.out.println("deque " + d + ", pollLast " + d.pollLast() + ", pollFirst " + d.pollFirst() + " -> " + d);
    }
}
```

### Example 2: Balanced brackets and postfix evaluation with a stack  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayDeque;
import java.util.Deque;

public class Example2 {
    static boolean balanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if ("([{".indexOf(c) >= 0) stack.push(c);
            else if (")]}".indexOf(c) >= 0) {
                if (stack.isEmpty()) return false;
                char open = stack.pop();
                if ("([{".indexOf(open) != ")]}".indexOf(c)) return false;
            }
        }
        return stack.isEmpty();
    }

    static double postfix(String expr) {
        Deque<Double> st = new ArrayDeque<>();
        for (String tok : expr.split(" ")) {
            switch (tok) {
                case "+" -> st.push(st.pop() + st.pop());
                case "*" -> st.push(st.pop() * st.pop());
                case "-" -> { double b = st.pop(), a = st.pop(); st.push(a - b); }
                case "/" -> { double b = st.pop(), a = st.pop(); st.push(a / b); }
                default -> st.push(Double.parseDouble(tok));
            }
        }
        return st.pop();
    }

    public static void main(String[] args) {
        for (String s : new String[] {"{[()()]}", "([)]", "((", "a*(b+c)-[d/e]"}) System.out.println(s + " balanced? " + balanced(s));
        System.out.println("postfix '5 1 2 + 4 * + 3 -' = " + postfix("5 1 2 + 4 * + 3 -"));
        System.out.println("postfix '230 10 * 0.9 *'  = " + postfix("230 10 * 0.9 *"));
    }
}
```

### Example 3: PriorityQueue: emergency room triage and top-K  ([`Example3.java`](Example3.java))

```java
import java.util.Comparator;
import java.util.PriorityQueue;

record Patient(String name, int severity, int arrival) { }

public class Example3 {
    public static void main(String[] args) {
        PriorityQueue<Patient> er = new PriorityQueue<>(
            Comparator.comparingInt(Patient::severity).reversed().thenComparingInt(Patient::arrival));
        er.offer(new Patient("Kabir", 3, 1));
        er.offer(new Patient("Leela", 9, 2));
        er.offer(new Patient("Manav", 5, 3));
        er.offer(new Patient("Nidhi", 9, 4));
        er.offer(new Patient("Ojas", 1, 5));
        while (!er.isEmpty()) {
            Patient p = er.poll();
            System.out.println("treat " + p.name() + " (severity " + p.severity() + ", arrived #" + p.arrival() + ")");
        }

        int[] loadsKw = {42, 87, 15, 66, 93, 28, 71, 55};
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();      // keep the 3 largest
        for (int x : loadsKw) {
            minHeap.offer(x);
            if (minHeap.size() > 3) minHeap.poll();
        }
        System.out.println("top 3 loads (heap order, not sorted): " + minHeap);
    }
}
```

## Practice

1. Simulate a printer queue where each job has a number of pages.
2. Reverse a string using a stack.
3. Find the k-th smallest element of an array with a max-heap of size k.
4. Implement a queue using two stacks.

---

[⬅ Day 072](../Day-072-Map-HashMap-LinkedHashMap-and-TreeMap/README.md) · [🏠 Home](../README.md) · [Day 074 ➡](../Day-074-Iterator-ListIterator-and-ConcurrentModificationException/README.md)
