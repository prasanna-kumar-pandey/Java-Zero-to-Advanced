# Day 068 · Generics: Generic Classes and Methods

_Generics and Collections_

## Why generics?
Before Java 5 collections held `Object`, needing casts and failing at run time. Generics give **compile-time type safety** and remove casts:
```java
List<String> names = new ArrayList<>();   // diamond <> infers the type
names.add("Asha");
String n = names.get(0);                  // no cast
// names.add(42);                         // compile error
```

## Generic classes
```java
class Box<T> {                  // T = type parameter
    private T value;
    void set(T v) { value = v; }
    T get() { return value; }
}
Box<Integer> b = new Box<>();
class Pair<K, V> { ... }        // several type parameters
```
Conventional names: `T` type, `E` element, `K` key, `V` value, `R` result, `N` number.

## Generic methods
```java
static <T> T firstOrDefault(List<T> list, T def) { ... }
String s = firstOrDefault(names, "none");   // T inferred
```

## Type erasure
Generic types exist only at compile time; at run time `List<String>` and `List<Integer>` are both just `List`. Consequences: no `new T()`, no `T[]` creation, no `instanceof List<String>`, no primitives as type arguments.

## Raw types
`List list = new ArrayList();` (no type argument) — legacy, unsafe, produces warnings. Don't use them.

## Examples

### Example 1: A generic class and a generic pair  ([`Example1.java`](Example1.java))

```java
class Box<T> {
    private T value;
    Box(T value) { this.value = value; }
    T get() { return value; }
    void set(T value) { this.value = value; }
    boolean isEmpty() { return value == null; }
    @Override public String toString() { return "Box[" + value + "]"; }
}

record Pair<K, V>(K first, V second) {
    <R> Pair<K, R> withSecond(R newSecond) { return new Pair<>(first, newSecond); }
}

public class Example1 {
    public static void main(String[] args) {
        Box<String> name = new Box<>("Prasanna");
        Box<Double> voltage = new Box<>(230.5);
        Box<int[]> readings = new Box<>(new int[] {1, 2, 3});
        String n = name.get();                                 // no cast needed
        double v = voltage.get();                              // unboxing
        System.out.println(name + " " + voltage + " length of n " + n.length() + ", v*2 " + v * 2 + ", array length " + readings.get().length);
        // name.set(42);   error: incompatible types: int cannot be converted to String

        Pair<String, Integer> p = new Pair<>("EM-7", 1520);
        Pair<String, Double> q = p.withSecond(1520.75);
        System.out.println(p + " -> " + q);
    }
}
```

### Example 2: Generic methods: swap, max, and a counting method  ([`Example2.java`](Example2.java))

```java
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Example2 {
    static <T> void swap(T[] arr, int i, int j) { T t = arr[i]; arr[i] = arr[j]; arr[j] = t; }

    static <T extends Comparable<T>> T max(List<T> list) {          // bounded: T must be comparable
        T best = list.get(0);
        for (T x : list) if (x.compareTo(best) > 0) best = x;
        return best;
    }

    static <T> int count(List<T> list, Predicate<T> test) {
        int c = 0;
        for (T x : list) if (test.test(x)) c++;
        return c;
    }

    @SafeVarargs
    static <T> List<T> listOf(T... items) {
        List<T> out = new java.util.ArrayList<>();
        for (T item : items) out.add(item);
        return out;
    }

    public static void main(String[] args) {
        String[] phases = {"R", "Y", "B"};
        swap(phases, 0, 2);
        System.out.println(Arrays.toString(phases));
        System.out.println("max int: " + max(List.of(42, 7, 99, 13)) + ", max string: " + max(List.of("pear", "apple", "zucchini")));
        System.out.println("count > 50: " + count(List.of(42, 7, 99, 13, 61), x -> x > 50));
        System.out.println("explicit type argument: " + Example2.<Double>listOf(1.5, 2.5));
    }
}
```

### Example 3: Type erasure and why raw types are dangerous  ([`Example3.java`](Example3.java))

```java
// WARNING EXPECTED: this example deliberately uses a raw type, so javac -Xlint warns about unchecked calls.
import java.util.ArrayList;
import java.util.List;

public class Example3 {
    @SuppressWarnings("rawtypes")
    static void addAnything(List rawList) {
        rawList.add(42);                                        // the compiler can't check this
    }

    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        List<Integer> numbers = new ArrayList<>();
        System.out.println("same class at run time? " + (names.getClass() == numbers.getClass()) + " -> " + names.getClass().getName());

        names.add("Asha");
        addAnything(names);                                     // heap pollution: an Integer inside List<String>
        System.out.println("list now: " + names);
        try {
            String s = names.get(1);                            // the failure happens far from the bug
            System.out.println(s);
        } catch (ClassCastException e) {
            System.out.println("ClassCastException when reading element 1");
        }
    }
}
```

## Practice

1. Write a generic `Stack<T>` class with push, pop, peek and isEmpty (use an `ArrayList<T>` inside).
2. Write `static <T> List<T> reverse(List<T> list)`.
3. Write a generic `Triple<A, B, C>` record.
4. Why can't you write `new T()` inside a generic class?

---

[⬅ Day 067](../Day-067-Wrapper-Classes-Autoboxing-and-Unboxing/README.md) · [🏠 Home](../README.md) · [Day 069 ➡](../Day-069-Bounded-Types-and-Wildcards/README.md)
