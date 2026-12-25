# Day 031 · Arrays: Creating, Accessing and Iterating

_Arrays_

## Arrays are objects
```java
int[] marks = new int[5];              // 5 ints, all 0 (default values!)
int[] primes = {2, 3, 5, 7, 11};       // initializer
String[] days = new String[7];         // 7 nulls
double[] v = new double[] {1.5, 2.5};  // anonymous array (can be passed directly)
```
- Size is fixed once created; `arr.length` (a field, no parentheses).
- Indexes 0 … length − 1. Out of range → `ArrayIndexOutOfBoundsException` (Java checks every access, unlike C).
- Elements get **default values**: 0, 0.0, false, '\u0000', null.
- An array variable holds a **reference**: `int[] b = a;` makes both names refer to the same array. Copy with `a.clone()` or `Arrays.copyOf`.
- `int[] a` (preferred) and `int a[]` both compile.

## Iterating
```java
for (int i = 0; i < a.length; i++) ...    // with index
for (int x : a) ...                       // for-each
Arrays.stream(a).sum()                    // streams (later)
```

## Examples

### Example 1: Creating arrays, default values and length  ([`Example1.java`](Example1.java))

```java
import java.util.Arrays;

public class Example1 {
    public static void main(String[] args) {
        int[] counts = new int[4];
        double[] readings = new double[3];
        boolean[] flags = new boolean[2];
        String[] names = new String[3];
        System.out.println(Arrays.toString(counts) + " " + Arrays.toString(readings) + " "
                + Arrays.toString(flags) + " " + Arrays.toString(names));

        int[] primes = {2, 3, 5, 7, 11, 13};
        System.out.println("length = " + primes.length + ", first = " + primes[0] + ", last = " + primes[primes.length - 1]);
        primes[2] = 99;
        System.out.println("after change: " + Arrays.toString(primes));

        try {
            System.out.println(primes[6]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("caught: " + e.getMessage());
        }
    }
}
```

### Example 2: References vs copies  ([`Example2.java`](Example2.java))

```java
import java.util.Arrays;

public class Example2 {
    public static void main(String[] args) {
        int[] original = {10, 20, 30};
        int[] sameArray = original;              // NOT a copy: two names, one array
        int[] copy = original.clone();           // a real copy
        int[] bigger = Arrays.copyOf(original, 5);
        int[] part = Arrays.copyOfRange(original, 1, 3);

        sameArray[0] = 999;
        System.out.println("original : " + Arrays.toString(original) + " (changed through sameArray!)");
        System.out.println("copy     : " + Arrays.toString(copy));
        System.out.println("bigger   : " + Arrays.toString(bigger));
        System.out.println("part     : " + Arrays.toString(part));
        System.out.println("original == copy? " + (original == copy) + ", Arrays.equals? " + Arrays.equals(copy, new int[] {10, 20, 30}));
    }
}
```

### Example 3: Statistics on an array of temperatures  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        double[] maxTemp = {31.2, 33.8, 35.1, 34.0, 29.6, 30.4, 32.9};

        double sum = 0, hottest = maxTemp[0];
        int hottestDay = 0;
        for (int i = 0; i < maxTemp.length; i++) {
            sum += maxTemp[i];
            if (maxTemp[i] > hottest) { hottest = maxTemp[i]; hottestDay = i; }
        }
        double avg = sum / maxTemp.length;
        System.out.printf("average %.2f C, hottest %s (%.1f C)%n", avg, days[hottestDay], hottest);
        System.out.print("above average:");
        for (int i = 0; i < maxTemp.length; i++) if (maxTemp[i] > avg) System.out.print(" " + days[i]);
        System.out.println();
        for (int i = 0; i < maxTemp.length; i++)
            System.out.printf("%s %5.1f %s%n", days[i], maxTemp[i], "*".repeat((int) (maxTemp[i] - 25)));
    }
}
```

## Practice

1. Read 10 numbers into an array and print them in reverse.
2. Count how many elements are even, odd, positive and negative.
3. What is printed by `int[] a = new int[3]; System.out.println(a);`? Why not the elements?
4. Create a copy of an array, change the copy and show that the original is unchanged.

---

[⬅ Day 030](../Day-030-Recursion-Problems-Tower-of-Hanoi-Permutations-and-Backtracking/README.md) · [🏠 Home](../README.md) · [Day 032 ➡](../Day-032-The-Arrays-Utility-Class/README.md)
