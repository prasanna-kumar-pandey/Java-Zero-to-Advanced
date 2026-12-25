# Day 057 · Records (Java 16)

_Object-Oriented Programming_

## Immutable data carriers in one line
```java
record Reading(String meter, double kwh) { }
```
The compiler generates: private final fields, a canonical constructor, accessors `meter()` and `kwh()` (no "get"), `equals`, `hashCode` and `toString`.

## Customising records
```java
record Range(int lo, int hi) {
    Range {                                     // compact constructor: validation
        if (lo > hi) throw new IllegalArgumentException("lo > hi");
    }
    Range(int single) { this(single, single); }  // extra constructors must delegate
    int length() { return hi - lo; }            // methods
    static Range of(int a, int b) { return new Range(Math.min(a, b), Math.max(a, b)); }
}
```
- Records are **final**, cannot extend other classes (they implicitly extend `java.lang.Record`) but can **implement interfaces**.
- No extra instance fields (static fields are allowed).
- Fields are shallowly immutable: copy mutable inputs (`List.copyOf`) in the compact constructor.

## Record patterns (Java 21)
```java
if (obj instanceof Point(int x, int y)) { ... }      // deconstruct
case Circle(Point(var x, var y), double r) -> ...   // nested patterns in switch
```

## Examples

### Example 1: A record with validation, extra methods and value equality  ([`Example1.java`](Example1.java))

```java
import java.util.HashSet;
import java.util.Set;

record Complex(double re, double im) {
    Complex {
        if (Double.isNaN(re) || Double.isNaN(im)) throw new IllegalArgumentException("NaN part");
    }

    static Complex polar(double magnitude, double angleDeg) {
        double a = Math.toRadians(angleDeg);
        return new Complex(magnitude * Math.cos(a), magnitude * Math.sin(a));
    }

    Complex plus(Complex o) { return new Complex(re + o.re, im + o.im); }
    Complex times(Complex o) { return new Complex(re * o.re - im * o.im, re * o.im + im * o.re); }
    double magnitude() { return Math.hypot(re, im); }
    double angleDeg() { return Math.toDegrees(Math.atan2(im, re)); }

    @Override
    public String toString() { return String.format("%.2f %s j%.2f", re, im < 0 ? "-" : "+", Math.abs(im)); }
}

public class Example1 {
    public static void main(String[] args) {
        Complex v = Complex.polar(230, 0);              // phasor voltage
        Complex z = new Complex(8, 6);                  // impedance 8 + j6 ohm
        System.out.println("V = " + v + ", Z = " + z + " |Z| = " + z.magnitude() + " angle " + String.format("%.2f", z.angleDeg()));
        System.out.println("Z + Z = " + z.plus(z) + ", Z * Z = " + z.times(z));
        System.out.println("records with equal values are equal: " + new Complex(8, 6).equals(z));
        Set<Complex> set = new HashSet<>();
        set.add(z);
        set.add(new Complex(8, 6));
        System.out.println("set size " + set.size() + ", accessor re(): " + z.re());
    }
}
```

### Example 2: Records implementing interfaces, with defensive copies  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

record Student(String name, int roll, List<Integer> marks) implements Comparable<Student> {
    Student {
        marks = List.copyOf(marks);                         // freeze the list: real immutability
    }

    double average() { return marks.stream().mapToInt(Integer::intValue).average().orElse(0); }

    public int compareTo(Student o) { return Integer.compare(roll, o.roll); }
}

public class Example2 {
    public static void main(String[] args) {
        List<Integer> m = new ArrayList<>(List.of(78, 85, 91));
        Student a = new Student("Vani", 12, m);
        m.add(10);                                          // does not affect the record
        List<Student> list = new ArrayList<>(List.of(a, new Student("Uday", 7, List.of(66, 72, 80)), new Student("Tara", 9, List.of(95, 92, 89))));
        list.sort(null);                                     // natural order (compareTo by roll)
        list.forEach(s -> System.out.printf("%-5s roll %2d avg %.2f marks %s%n", s.name(), s.roll(), s.average(), s.marks()));
        list.sort(Comparator.comparingDouble(Student::average).reversed());
        System.out.println("topper: " + list.get(0).name());
        try { a.marks().add(100); } catch (UnsupportedOperationException e) { System.out.println("marks list cannot be changed"); }
    }
}
```

### Example 3: Record patterns: deconstructing records (Java 21)  ([`Example3.java`](Example3.java))

```java
record Point(double x, double y) { }
record Line(Point from, Point to) { }
record Circle(Point center, double radius) { }

public class Example3 {
    static String describe(Object shape) {
        return switch (shape) {
            case Circle(Point(var x, var y), double r) when r == 0 -> "a dot at (" + x + ", " + y + ")";
            case Circle(Point c, double r) -> String.format("circle at %s, area %.2f", c, Math.PI * r * r);
            case Line(Point(var x1, var y1), Point(var x2, var y2)) -> String.format("line of length %.2f", Math.hypot(x2 - x1, y2 - y1));
            case Point p -> "just a point " + p;
            default -> "unknown";
        };
    }

    public static void main(String[] args) {
        Object[] shapes = {new Circle(new Point(1, 1), 2), new Circle(new Point(4, 5), 0), new Line(new Point(0, 0), new Point(3, 4)), new Point(7, 8), "text"};
        for (Object s : shapes) System.out.println(describe(s));
        Object o = new Point(2, 3);
        if (o instanceof Point(double x, double y)) System.out.println("instanceof pattern: x + y = " + (x + y));
    }
}
```

## Practice

1. Create `record Product(String name, double price, int qty)` with a `total()` method and validation.
2. Use a record as a `HashMap` key for (row, column) positions.
3. Deconstruct a nested record with a record pattern in a switch.
4. Why can't a record have extra instance fields?

---

[⬅ Day 056](../Day-056-Enums/README.md) · [🏠 Home](../README.md) · [Day 058 ➡](../Day-058-Sealed-Classes-and-Interfaces-Java-17/README.md)
