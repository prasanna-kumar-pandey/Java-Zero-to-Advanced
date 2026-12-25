# Day 054 · The Object Class: toString, equals and hashCode

_Object-Oriented Programming_

## Every class extends Object
Important methods inherited from `java.lang.Object`:
| Method | Default behaviour | Override when |
|--------|-------------------|---------------|
| `toString()` | `ClassName@hexHash` | almost always (debugging, logging) |
| `equals(Object o)` | same object (`==`) | objects with the same data should be equal |
| `hashCode()` | identity based | **whenever you override equals** |
| `getClass()` | runtime class | (final) |
| `clone()` | protected, shallow copy | rarely (see cloning) |
| `finalize()` | deprecated, don't use | never |
| `wait/notify/notifyAll` | thread coordination | (final) |

## The equals contract
Reflexive (`a.equals(a)`), symmetric, transitive, consistent, and `a.equals(null)` is false.

## The hashCode contract
If `a.equals(b)` then `a.hashCode() == b.hashCode()`. Breaking this makes `HashMap` and `HashSet` behave wrongly (duplicates, lookups that fail). Use `Objects.hash(field1, field2)` and `Objects.equals`.

Records generate all three automatically.

## Examples

### Example 1: Overriding toString, equals and hashCode correctly  ([`Example1.java`](Example1.java))

```java
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Point {
    private final int x, y;
    Point(int x, int y) { this.x = x; this.y = y; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Point p)) return false;
        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() { return Objects.hash(x, y); }

    @Override
    public String toString() { return "(" + x + ", " + y + ")"; }
}

class RawPoint {                                    // no overrides
    final int x, y;
    RawPoint(int x, int y) { this.x = x; this.y = y; }
}

public class Example1 {
    public static void main(String[] args) {
        Point a = new Point(3, 4), b = new Point(3, 4);
        System.out.println("Point: a == b " + (a == b) + ", a.equals(b) " + a.equals(b) + ", hashes " + (a.hashCode() == b.hashCode()) + ", " + a);
        Set<Point> set = new HashSet<>(Set.of(a));
        System.out.println("set contains (3,4)? " + set.contains(new Point(3, 4)));

        RawPoint r1 = new RawPoint(3, 4), r2 = new RawPoint(3, 4);
        System.out.println("RawPoint: equals " + r1.equals(r2) + ", toString " + r1.toString().replaceAll("@.*", "@<hash>"));
    }
}
```

### Example 2: What goes wrong when equals is overridden without hashCode  ([`Example2.java`](Example2.java))

```java
import java.util.HashMap;
import java.util.Map;

@SuppressWarnings("overrides")                 // javac -Xlint warns about exactly this mistake
class BadKey {
    final String meterId;
    BadKey(String id) { meterId = id; }
    @Override public boolean equals(Object o) { return o instanceof BadKey k && k.meterId.equals(meterId); }
    // hashCode() NOT overridden -> equal keys land in different buckets
}

class GoodKey {
    final String meterId;
    GoodKey(String id) { meterId = id; }
    @Override public boolean equals(Object o) { return o instanceof GoodKey k && k.meterId.equals(meterId); }
    @Override public int hashCode() { return meterId.hashCode(); }
}

public class Example2 {
    public static void main(String[] args) {
        Map<BadKey, Double> bad = new HashMap<>();
        bad.put(new BadKey("EM-7"), 1234.5);
        System.out.println("BadKey lookup : " + bad.get(new BadKey("EM-7")) + "  (lost!)");
        bad.put(new BadKey("EM-7"), 99.0);
        System.out.println("BadKey map size: " + bad.size() + " (duplicate keys)");

        Map<GoodKey, Double> good = new HashMap<>();
        good.put(new GoodKey("EM-7"), 1234.5);
        good.put(new GoodKey("EM-7"), 99.0);
        System.out.println("GoodKey lookup : " + good.get(new GoodKey("EM-7")) + ", size " + good.size());
    }
}
```

### Example 3: getClass vs instanceof in equals, and the equals contract  ([`Example3.java`](Example3.java))

```java
import java.util.Objects;

class Money {
    final long paise;
    final String currency;
    Money(long paise, String currency) { this.paise = paise; this.currency = currency; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;     // strict: subclasses are never equal
        Money m = (Money) o;
        return paise == m.paise && Objects.equals(currency, m.currency);
    }

    @Override public int hashCode() { return Objects.hash(paise, currency); }
    @Override public String toString() { return String.format("%s %d.%02d", currency, paise / 100, paise % 100); }
}

public class Example3 {
    public static void main(String[] args) {
        Money a = new Money(15050, "INR"), b = new Money(15050, "INR"), c = new Money(15050, "INR");
        System.out.println(a + " reflexive " + a.equals(a) + ", symmetric " + (a.equals(b) == b.equals(a))
                + ", transitive " + (a.equals(b) && b.equals(c) && a.equals(c)) + ", null " + a.equals(null));
        System.out.println("different currency: " + a.equals(new Money(15050, "USD")));
        System.out.println("getClass: " + a.getClass().getName());
    }
}
```

## Practice

1. Write `equals`, `hashCode` and `toString` for a `Book` identified by ISBN.
2. Put two equal `Book` objects into a `HashSet` and check its size.
3. Explain why `getClass()` and `instanceof` give different behaviour in `equals` with subclasses.
4. What does `Objects.hash(a, b, c)` do internally?

---

[⬅ Day 053](../Day-053-The-final-Keyword-and-Effectively-Final/README.md) · [🏠 Home](../README.md) · [Day 055 ➡](../Day-055-Nested-Inner-Local-and-Anonymous-Classes/README.md)
