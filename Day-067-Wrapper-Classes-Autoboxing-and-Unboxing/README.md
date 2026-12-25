# Day 067 · Wrapper Classes, Autoboxing and Unboxing

_Generics and Collections_

## A class for every primitive
| Primitive | Wrapper | | Primitive | Wrapper |
|-----------|---------|--|-----------|---------|
| `byte` | `Byte` | | `float` | `Float` |
| `short` | `Short` | | `double` | `Double` |
| `int` | `Integer` | | `char` | `Character` |
| `long` | `Long` | | `boolean` | `Boolean` |

Collections and generics work only with **objects**, so `List<int>` is impossible — use `List<Integer>`.

## Autoboxing and unboxing (Java 5)
```java
Integer a = 5;           // autoboxing: Integer.valueOf(5)
int b = a + 1;           // unboxing: a.intValue()
```

## Traps
1. **`==` on wrappers** compares references. `Integer` caches −128…127, so `Integer x = 127, y = 127; x == y` is true but with 128 it is false. Use `equals`.
2. **Unboxing null** → `NullPointerException` (`int n = map.get("missing");`).
3. **Performance**: boxing in tight loops creates many objects (`Long sum` vs `long sum`).
4. `list.remove(1)` removes **index 1**; `list.remove(Integer.valueOf(1))` removes the value 1.

## Useful static methods
`Integer.parseInt`, `valueOf`, `toBinaryString`, `MAX_VALUE`, `compare`, `sum`, `max`, `Double.isNaN`, `Character.isDigit`, `Boolean.parseBoolean`.

## Examples

### Example 1: Boxing, unboxing and useful wrapper methods  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        List<Integer> marks = new ArrayList<>();
        marks.add(78);                         // autoboxing int -> Integer
        marks.add(91);
        marks.add(64);
        int total = 0;
        for (int m : marks) total += m;        // unboxing Integer -> int
        System.out.println("marks " + marks + " total " + total);

        System.out.println("Integer.parseInt(\"2026\") + 1 = " + (Integer.parseInt("2026") + 1));
        System.out.println("Double.valueOf(\"3.5\") * 2 = " + Double.valueOf("3.5") * 2);
        System.out.println("Integer.MAX_VALUE = " + Integer.MAX_VALUE + ", Long.MIN_VALUE = " + Long.MIN_VALUE);
        System.out.println("Integer.compare(3, 7) = " + Integer.compare(3, 7) + ", Integer.max(3, 7) = " + Integer.max(3, 7));
        System.out.println("Integer.toHexString(255) = " + Integer.toHexString(255) + ", bitCount(255) = " + Integer.bitCount(255));
        System.out.println("Boolean.parseBoolean(\"TRUE\") = " + Boolean.parseBoolean("TRUE") + ", Character.isDigit('7') = " + Character.isDigit('7'));
        System.out.println("Double.isNaN(0.0 / 0) = " + Double.isNaN(0.0 / 0) + ", Double.compare(0.1 + 0.2, 0.3) = " + Double.compare(0.1 + 0.2, 0.3));
    }
}
```

### Example 2: The Integer cache trap and comparing wrappers  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        Integer a = 127, b = 127;
        Integer c = 128, d = 128;
        System.out.println("127 == 127 : " + (a == b) + "  (cached objects)");
        System.out.println("128 == 128 : " + (c == d) + " (different objects!)");
        System.out.println("128 equals : " + c.equals(d));
        System.out.println("intValue ==: " + (c.intValue() == d.intValue()));

        Long big = 100L;
        System.out.println("Long 100 equals Integer 100? " + big.equals(100) + " (different types)");
        System.out.println("Long 100 equals 100L? " + big.equals(100L));
    }
}
```

### Example 3: NullPointerException from unboxing and the remove(int) trap  ([`Example3.java`](Example3.java))

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Example3 {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        stock.put("MCB", 40);
        try {
            int fuses = stock.get("fuse");                 // get returns null -> unboxing fails
            System.out.println(fuses);
        } catch (NullPointerException e) {
            System.out.println("NPE while unboxing a missing value");
        }
        int fuses = stock.getOrDefault("fuse", 0);         // safe
        System.out.println("fuses = " + fuses);

        List<Integer> nums = new ArrayList<>(List.of(5, 1, 7, 1, 9));
        nums.remove(1);                                    // removes INDEX 1
        System.out.println("after remove(1): " + nums);
        nums.remove(Integer.valueOf(1));                   // removes VALUE 1
        System.out.println("after remove(Integer.valueOf(1)): " + nums);

        long t0 = System.nanoTime();
        Long boxed = 0L;
        for (int i = 0; i < 2_000_000; i++) boxed += i;    // creates millions of Long objects
        long t1 = System.nanoTime();
        long prim = 0;
        for (int i = 0; i < 2_000_000; i++) prim += i;
        long t2 = System.nanoTime();
        System.out.println("same sum: " + (boxed == prim) + ", primitive loop faster: " + ((t2 - t1) < (t1 - t0)));
    }
}
```

## Practice

1. Store 10 random temperatures in a `List<Double>` and find the maximum.
2. Explain why `new Integer(5)` is deprecated and `Integer.valueOf(5)` is preferred.
3. Count how many strings in a list can be parsed as integers.
4. Predict the output of `Integer x = 1000; int y = 1000; System.out.println(x == y);`.

---

[⬅ Day 066](../Day-066-try-with-resources-Assertions-and-Best-Practices/README.md) · [🏠 Home](../README.md) · [Day 068 ➡](../Day-068-Generics-Generic-Classes-and-Methods/README.md)
