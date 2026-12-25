# Day 074 · Iterator, ListIterator and ConcurrentModificationException

_Generics and Collections_

## Iterator
Every `Collection` gives an `Iterator`: `hasNext()`, `next()`, `remove()`. The for-each loop uses it behind the scenes.
```java
Iterator<String> it = list.iterator();
while (it.hasNext()) if (it.next().isBlank()) it.remove();   // safe removal
```

## Fail-fast iterators
Changing a collection (add/remove) while iterating over it with for-each throws **`ConcurrentModificationException`**. Fixes: `iterator.remove()`, `removeIf`, iterate over a copy, or concurrent collections (`CopyOnWriteArrayList`).

## ListIterator
For lists: moves both ways (`hasPrevious`, `previous`), knows indexes (`nextIndex`), and can `set` and `add` while iterating.

## Making your own class iterable
Implement `Iterable<T>` (method `iterator()`) → objects work in for-each loops.

## Examples

### Example 1: Safe and unsafe removal while iterating  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        List<Integer> readings = new ArrayList<>(List.of(230, -1, 231, 0, 229, -1, 232));
        try {
            for (Integer r : readings) if (r <= 0) readings.remove(r);       // modifying during for-each
        } catch (ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException!");
        }

        List<Integer> data = new ArrayList<>(List.of(230, -1, 231, 0, 229, -1, 232));
        Iterator<Integer> it = data.iterator();
        while (it.hasNext()) if (it.next() <= 0) it.remove();               // the right way
        System.out.println("cleaned with Iterator.remove: " + data);

        List<Integer> data2 = new ArrayList<>(List.of(230, -1, 231, 0, 229, -1, 232));
        data2.removeIf(r -> r <= 0);                                          // shortest
        System.out.println("cleaned with removeIf      : " + data2);
    }
}
```

### Example 2: ListIterator: walking both ways and editing in place  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Example2 {
    public static void main(String[] args) {
        List<String> steps = new ArrayList<>(List.of("isolate", "test", "repair", "energise"));
        ListIterator<String> it = steps.listIterator();
        while (it.hasNext()) {
            int i = it.nextIndex();
            String s = it.next();
            it.set((i + 1) + "." + s.toUpperCase());              // replace the current element
            if (s.equals("isolate")) it.add("2.EARTH (added)");    // insert after it
        }
        System.out.println(steps);
        StringBuilder back = new StringBuilder("backwards:");
        while (it.hasPrevious()) back.append(' ').append(it.previous());
        System.out.println(back);
    }
}
```

### Example 3: A custom Iterable: a range with a step  ([`Example3.java`](Example3.java))

```java
import java.util.Iterator;
import java.util.NoSuchElementException;

class Range implements Iterable<Double> {
    private final double start, end, step;
    Range(double start, double end, double step) { this.start = start; this.end = end; this.step = step; }

    @Override
    public Iterator<Double> iterator() {
        return new Iterator<>() {
            private int i = 0;
            public boolean hasNext() { return start + i * step <= end + 1e-9; }
            public Double next() {
                if (!hasNext()) throw new NoSuchElementException();
                return start + step * i++;
            }
        };
    }
}

public class Example3 {
    public static void main(String[] args) {
        for (double pf : new Range(0.7, 1.0, 0.05))
            System.out.printf("pf %.2f -> current for 10 kW at 230 V = %.2f A%n", pf, 10_000 / (230 * pf));
    }
}
```

## Practice

1. Remove all strings shorter than 3 characters from a list using an Iterator.
2. Use a ListIterator to double every number in a list in place.
3. Make a `Fibonacci implements Iterable<Long>` that yields the first n numbers.
4. Why does `CopyOnWriteArrayList` not throw ConcurrentModificationException?

---

[⬅ Day 073](../Day-073-Queue-Deque-Stack-and-PriorityQueue/README.md) · [🏠 Home](../README.md) · [Day 075 ➡](../Day-075-Comparable-and-Comparator/README.md)
