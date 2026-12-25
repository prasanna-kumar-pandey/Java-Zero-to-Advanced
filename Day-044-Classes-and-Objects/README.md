# Day 044 · Classes and Objects

_Object-Oriented Programming_

## Class = blueprint, object = instance
```java
class Transformer {                 // class: fields (state) + methods (behaviour)
    String id;
    double ratingKva;
    double loadKva;

    double loadPercent() { return 100 * loadKva / ratingKva; }
}

Transformer t1 = new Transformer();   // object created on the heap, t1 holds a reference
t1.id = "TR-01";
```
- `new` allocates memory, sets fields to default values (0, false, null), runs the constructor, returns a reference.
- Each object has **its own copy** of instance fields; methods are shared.
- Two variables can refer to the same object (`t2 = t1`). An object with no references left is collected by the **garbage collector**.
- One `.java` file may contain many classes, but only **one public class**, whose name must match the file.

## The four pillars
| Pillar | Meaning |
|--------|---------|
| **Encapsulation** | hide data, expose behaviour through methods |
| **Abstraction** | show what an object does, hide how |
| **Inheritance** | a class reuses and extends another |
| **Polymorphism** | one interface, many forms (overloading, overriding) |

## Examples

### Example 1: A first class with fields and methods  ([`Example1.java`](Example1.java))

```java
class Transformer {
    String id;
    double ratingKva;
    double loadKva;

    double loadPercent() { return 100 * loadKva / ratingKva; }

    boolean overloaded() { return loadKva > ratingKva; }

    void addLoad(double kva) { loadKva += kva; }

    String describe() {
        return String.format("%s: %.0f/%.0f kVA (%.1f%%)%s", id, loadKva, ratingKva, loadPercent(), overloaded() ? " OVERLOADED" : "");
    }
}

public class Example1 {
    public static void main(String[] args) {
        Transformer t1 = new Transformer();
        t1.id = "TR-01";
        t1.ratingKva = 250;
        t1.loadKva = 180;

        Transformer t2 = new Transformer();
        t2.id = "TR-02";
        t2.ratingKva = 100;
        t2.addLoad(60);
        t2.addLoad(55);

        System.out.println(t1.describe());
        System.out.println(t2.describe());

        Transformer alias = t1;          // same object, two references
        alias.addLoad(30);
        System.out.println("through t1 after change via alias: " + t1.describe());
        System.out.println("t1 == alias: " + (t1 == alias) + ", t1 == t2: " + (t1 == t2));
    }
}
```

### Example 2: Default values of fields and null references  ([`Example2.java`](Example2.java))

```java
class Student {
    String name;          // null
    int roll;             // 0
    double cgpa;          // 0.0
    boolean hostel;       // false
    char section;         // '\u0000'
}

public class Example2 {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println("name=" + s.name + " roll=" + s.roll + " cgpa=" + s.cgpa + " hostel=" + s.hostel + " section=" + (int) s.section);

        Student nobody = null;
        try {
            System.out.println(nobody.name);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        }
    }
}
```

### Example 3: An array of objects: a small inventory  ([`Example3.java`](Example3.java))

```java
class Item {
    String name;
    int quantity;
    double price;

    double value() { return quantity * price; }
}

public class Example3 {
    static Item make(String name, int q, double p) {
        Item it = new Item();
        it.name = name;
        it.quantity = q;
        it.price = p;
        return it;
    }

    public static void main(String[] args) {
        Item[] stock = {
            make("MCB 32A", 40, 185.0),
            make("Copper wire 2.5mm (90 m)", 12, 2350.0),
            make("Energy meter", 8, 1499.0),
            make("LED panel 18W", 55, 420.0),
        };
        double total = 0;
        Item costliest = stock[0];
        for (Item it : stock) {
            System.out.printf("%-26s %4d x %8.2f = %10.2f%n", it.name, it.quantity, it.price, it.value());
            total += it.value();
            if (it.value() > costliest.value()) costliest = it;
        }
        System.out.printf("total stock value Rs %.2f, biggest share: %s%n", total, costliest.name);
    }
}
```

## Practice

1. Create a `Book` class with title, author, price and a method `discountedPrice(percent)`.
2. Create 3 `Circle` objects with different radii and print their areas.
3. What happens in memory when you write `Book b2 = b1;`?
4. Write a `Rectangle` class with `area()`, `perimeter()` and `isSquare()`.

---

[⬅ Day 043](../Day-043-Text-Blocks-Formatting-and-Useful-String-Utilities/README.md) · [🏠 Home](../README.md) · [Day 045 ➡](../Day-045-Constructors-this-and-Constructor-Chaining/README.md)
