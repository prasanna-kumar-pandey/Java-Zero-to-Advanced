# Day 049 · Inheritance and super

_Object-Oriented Programming_

## extends: IS-A relationship
```java
class Vehicle { ... }
class Car extends Vehicle { ... }     // a Car IS-A Vehicle
```
- The subclass inherits all non-private fields and methods (private ones exist but aren't accessible directly).
- Java supports **single inheritance** of classes (one parent), multilevel (A → B → C) and hierarchical (many children). Multiple inheritance of **types** works through interfaces.
- Every class ultimately extends **`java.lang.Object`**.

## super
- `super(...)` calls the parent constructor — must be the first statement. If you don't write it, Java inserts `super()` (so the parent needs a no-arg constructor, or you must call another one).
- `super.method()` calls the parent's version of an overridden method.
- `super.field` reaches a hidden parent field.

## protected
Visible to subclasses (even in other packages) and the same package.

## When to inherit
Only for a true IS-A relationship. For HAS-A (a Car has an Engine) use **composition**.

## Examples

### Example 1: A three-level hierarchy with super(...)  ([`Example1.java`](Example1.java))

```java
class Employee {
    protected final String name;
    protected final double basic;

    Employee(String name, double basic) {
        this.name = name;
        this.basic = basic;
        System.out.println("  Employee constructor: " + name);
    }

    double salary() { return basic + 0.4 * basic; }        // basic + 40% DA

    String info() { return String.format("%-8s %-13s Rs %,10.2f", name, getClass().getSimpleName(), salary()); }
}

class Engineer extends Employee {
    protected final double siteAllowance;

    Engineer(String name, double basic, double siteAllowance) {
        super(name, basic);                                 // must come first
        this.siteAllowance = siteAllowance;
        System.out.println("  Engineer constructor");
    }

    @Override
    double salary() { return super.salary() + siteAllowance; }
}

class ChiefEngineer extends Engineer {
    private final int teamSize;

    ChiefEngineer(String name, double basic, double siteAllowance, int teamSize) {
        super(name, basic, siteAllowance);
        this.teamSize = teamSize;
        System.out.println("  ChiefEngineer constructor");
    }

    @Override
    double salary() { return super.salary() + 1500 * teamSize; }
}

public class Example1 {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Omkar", 30_000),
            new Engineer("Pallavi", 45_000, 8_000),
            new ChiefEngineer("Raghav", 70_000, 12_000, 6),
        };
        for (Employee e : staff) System.out.println(e.info());
    }
}
```

### Example 2: Hierarchical inheritance: different children of one parent  ([`Example2.java`](Example2.java))

```java
class Shape {
    protected final String color;

    Shape(String color) { this.color = color; }

    double area() { return 0; }

    @Override
    public String toString() { return String.format("%-10s %-6s area %8.2f", getClass().getSimpleName(), color, area()); }
}

class Circle extends Shape {
    private final double r;
    Circle(String color, double r) { super(color); this.r = r; }
    @Override double area() { return Math.PI * r * r; }
}

class Rectangle extends Shape {
    protected final double w, h;
    Rectangle(String color, double w, double h) { super(color); this.w = w; this.h = h; }
    @Override double area() { return w * h; }
}

class Square extends Rectangle {                      // multilevel: Shape -> Rectangle -> Square
    Square(String color, double side) { super(color, side, side); }
}

public class Example2 {
    public static void main(String[] args) {
        Shape[] shapes = {new Circle("red", 2), new Rectangle("blue", 3, 4.5), new Square("green", 5)};
        double total = 0;
        for (Shape s : shapes) { System.out.println(s); total += s.area(); }
        System.out.printf("total area %.2f%n", total);
        System.out.println("Square is a Rectangle? " + (shapes[2] instanceof Rectangle) + ", superclass: " + Square.class.getSuperclass().getSimpleName());
    }
}
```

### Example 3: super.field, hidden fields and the implicit super() call  ([`Example3.java`](Example3.java))

```java
class Device {
    protected String name = "generic device";
    Device() { System.out.println("Device() runs first (inserted super() call)"); }
    void start() { System.out.println("Device.start: self-test"); }
}

class Inverter extends Device {
    protected String name = "solar inverter";        // hides the parent's field (avoid this in real code)

    @Override
    void start() {
        super.start();                               // reuse the parent's behaviour
        System.out.println("Inverter.start: syncing with grid");
    }

    void names() { System.out.println("this.name = " + this.name + ", super.name = " + super.name); }
}

public class Example3 {
    public static void main(String[] args) {
        Inverter inv = new Inverter();
        inv.start();
        inv.names();
        Device d = inv;
        System.out.println("field through a Device reference: " + d.name + " (fields are not polymorphic)");
    }
}
```

## Practice

1. Create `Vehicle → Car → ElectricCar` and override a `range()` method using `super.range()`.
2. What error do you get if the parent has only a constructor with parameters and the child does not call `super(...)`?
3. Model `Person → Student` and `Person → Teacher` with a shared `introduce()` method.
4. Why does Java not allow `class C extends A, B`?

---

[⬅ Day 048](../Day-048-Packages-and-Imports/README.md) · [🏠 Home](../README.md) · [Day 050 ➡](../Day-050-Method-Overriding-and-Polymorphism/README.md)
