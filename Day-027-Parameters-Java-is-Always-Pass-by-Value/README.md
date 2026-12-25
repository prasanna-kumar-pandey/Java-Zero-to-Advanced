# Day 027 · Parameters: Java is Always Pass-by-Value

_Methods_

## The rule
Java passes **a copy of the value** of every argument:
- For a **primitive**, the copy is the number itself → the method cannot change the caller's variable.
- For an **object**, the value is the **reference** (address) → the method gets a copy of the reference, pointing to the **same object**.
  - It **can change the object's contents** (`list.add(...)`, `arr[0] = 9`, `acc.balance = 0`).
  - It **cannot make the caller's variable point to a different object** (reassigning the parameter changes only the copy).

That is why the famous `swap(int a, int b)` doesn't work in Java, and why "Java is pass-by-reference for objects" is a myth (it is pass-by-value of references).

## Returning several values
A method returns one value. Return an object (a **record** is perfect), an array, or modify a passed-in object.

## final parameters
`void f(final int x)` — x cannot be reassigned in the method (documentation and safety).

## Examples

### Example 1: Primitives vs objects as parameters  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example1 {
    static void tryChange(int n) { n = 100; }
    static void changeArray(int[] arr) { arr[0] = 100; }               // changes the shared object
    static void replaceArray(int[] arr) { arr = new int[] {7, 7, 7}; } // changes only the local copy of the reference
    static void addItem(List<String> list) { list.add("added inside"); }

    public static void main(String[] args) {
        int x = 5;
        tryChange(x);
        System.out.println("x after tryChange: " + x);

        int[] a = {1, 2, 3};
        changeArray(a);
        System.out.println("a[0] after changeArray: " + a[0]);
        replaceArray(a);
        System.out.println("a after replaceArray: " + java.util.Arrays.toString(a) + " (not 7 7 7)");

        List<String> items = new ArrayList<>();
        addItem(items);
        System.out.println("items: " + items);
    }
}
```

### Example 2: Why swap does not work, and what does  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    static void swap(int a, int b) { int t = a; a = b; b = t; }        // swaps the copies only

    static void swap(int[] arr, int i, int j) { int t = arr[i]; arr[i] = arr[j]; arr[j] = t; }

    static class Box { int value; Box(int v) { value = v; } }
    static void swapContents(Box p, Box q) { int t = p.value; p.value = q.value; q.value = t; }

    public static void main(String[] args) {
        int x = 1, y = 2;
        swap(x, y);
        System.out.println("primitive swap: x=" + x + " y=" + y + " (unchanged)");

        int[] nums = {1, 2};
        swap(nums, 0, 1);
        System.out.println("array swap: " + nums[0] + " " + nums[1]);

        Box b1 = new Box(1), b2 = new Box(2);
        swapContents(b1, b2);
        System.out.println("box contents swap: " + b1.value + " " + b2.value);
    }
}
```

### Example 3: Returning several values with a record  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    record Stats(double min, double max, double mean, double stdDev) { }

    static Stats stats(double[] x) {
        double min = x[0], max = x[0], sum = 0, sumSq = 0;
        for (double v : x) {
            min = Math.min(min, v);
            max = Math.max(max, v);
            sum += v;
            sumSq += v * v;
        }
        double mean = sum / x.length;
        return new Stats(min, max, mean, Math.sqrt(sumSq / x.length - mean * mean));
    }

    record QuotientRemainder(int q, int r) { }

    static QuotientRemainder divide(int a, int b) { return new QuotientRemainder(a / b, a % b); }

    public static void main(String[] args) {
        Stats s = stats(new double[] {229.5, 231.0, 230.2, 228.7, 232.1, 230.0});
        System.out.println(s);
        System.out.printf("mean %.2f V, spread %.3f V%n", s.mean(), s.stdDev());
        QuotientRemainder qr = divide(47, 5);
        System.out.println("47 / 5 -> quotient " + qr.q() + ", remainder " + qr.r());
    }
}
```

## Practice

1. Write a method that doubles every element of an array in place.
2. Write a method that tries to set a String parameter to "changed". Does the caller see it? Why?
3. Return the roots of a quadratic equation as a record.
4. Explain in one sentence why Java is "pass-by-value of references".

---

[⬅ Day 026](../Day-026-Methods-Defining-Calling-and-Returning-Values/README.md) · [🏠 Home](../README.md) · [Day 028 ➡](../Day-028-Method-Overloading-Varargs-and-Scope/README.md)
