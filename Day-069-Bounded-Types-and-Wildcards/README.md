# Day 069 · Bounded Types and Wildcards

_Generics and Collections_

## Bounded type parameters
```java
<T extends Number> double sum(List<T> list)          // T is Number or a subclass
<T extends Comparable<? super T>> void sort(List<T>)  // the classic sort signature
<T extends Shape & Comparable<T>>                     // several bounds (class first)
```

## Wildcards: `?`
`List<Integer>` is **not** a `List<Number>` (generics are invariant). Wildcards add flexibility:
| Wildcard | Read | Write | Use |
|----------|------|-------|-----|
| `List<?>` | as Object | nothing (except null) | any list |
| `List<? extends Number>` | as Number | nothing | a **producer** you read from |
| `List<? super Integer>` | as Object | Integers | a **consumer** you write to |

## PECS: Producer Extends, Consumer Super
```java
static <T> void copy(List<? super T> dest, List<? extends T> src)   // Collections.copy
```

## Examples

### Example 1: Upper-bounded types: summing any kind of number  ([`Example1.java`](Example1.java))

```java
import java.util.List;

public class Example1 {
    static double sum(List<? extends Number> nums) {          // List<Integer>, List<Double>, ...
        double s = 0;
        for (Number n : nums) s += n.doubleValue();
        return s;
    }

    static <T extends Number & Comparable<T>> T largest(List<T> list) {   // two bounds
        T best = list.get(0);
        for (T x : list) if (x.compareTo(best) > 0) best = x;
        return best;
    }

    public static void main(String[] args) {
        List<Integer> units = List.of(120, 85, 240);
        List<Double> volts = List.of(229.5, 231.2, 230.0);
        List<Long> bytes = List.of(1_000_000_000L, 2_500_000_000L);
        System.out.println("sum ints " + sum(units) + ", sum doubles " + sum(volts) + ", sum longs " + sum(bytes));
        System.out.println("largest " + largest(units) + ", " + largest(volts));
        // List<Number> nums = units;   error: List<Integer> is not a List<Number>
    }
}
```

### Example 2: Lower bounds and PECS: a consumer list  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    static void addSquares(List<? super Integer> out, int n) {     // can write Integers
        for (int i = 1; i <= n; i++) out.add(i * i);
    }

    static <T> void copy(List<? super T> dest, List<? extends T> src) {   // PECS
        for (T item : src) dest.add(item);
    }

    static void printAll(List<?> list) {                              // unbounded: only read as Object
        StringBuilder sb = new StringBuilder();
        for (Object o : list) sb.append(o).append(' ');
        System.out.println(sb.toString().trim() + "  (size " + list.size() + ")");
    }

    public static void main(String[] args) {
        List<Number> numbers = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        addSquares(numbers, 5);
        addSquares(objects, 3);
        printAll(numbers);
        printAll(objects);

        List<Object> all = new ArrayList<>(List.of("start"));
        copy(all, List.of(1.5, 2.5));
        copy(all, List.of("x", "y"));
        printAll(all);
    }
}
```

### Example 3: A generic bounded class: statistics for any numeric type  ([`Example3.java`](Example3.java))

```java
import java.util.ArrayList;
import java.util.List;

class Stats<N extends Number> {
    private final List<N> values = new ArrayList<>();

    void add(N value) { values.add(value); }

    double mean() { return values.stream().mapToDouble(Number::doubleValue).average().orElse(Double.NaN); }

    double stdDev() {
        double m = mean();
        return Math.sqrt(values.stream().mapToDouble(v -> Math.pow(v.doubleValue() - m, 2)).average().orElse(0));
    }

    boolean sameMeanAs(Stats<?> other) { return Math.abs(mean() - other.mean()) < 1e-9; }   // any Stats
}

public class Example3 {
    public static void main(String[] args) {
        Stats<Integer> marks = new Stats<>();
        for (int m : new int[] {62, 75, 88, 91, 70}) marks.add(m);
        Stats<Double> freq = new Stats<>();
        for (double f : new double[] {49.98, 50.01, 50.03, 49.97}) freq.add(f);
        System.out.printf("marks mean %.2f sd %.2f%n", marks.mean(), marks.stdDev());
        System.out.printf("frequency mean %.4f sd %.4f%n", freq.mean(), freq.stdDev());
        Stats<Long> l = new Stats<>();
        l.add(77L); l.add(80L);
        System.out.println("same mean as marks? " + marks.sameMeanAs(new Stats<Integer>()) + ", " + l.mean());
        // Stats<String> s;   error: String is not within the bound Number
    }
}
```

## Practice

1. Write `static double average(Collection<? extends Number> c)`.
2. Write `static void fill(List<? super Double> list, int n)` that adds n random doubles.
3. Explain PECS using `Collections.copy` as the example.
4. Why does `List<?>` not allow `list.add("x")`?

---

[⬅ Day 068](../Day-068-Generics-Generic-Classes-and-Methods/README.md) · [🏠 Home](../README.md) · [Day 070 ➡](../Day-070-The-Collections-Framework-and-List-ArrayList-LinkedList/README.md)
