# Day 045 · Constructors, this and Constructor Chaining

_Object-Oriented Programming_

## Constructors
```java
class Account {
    String holder;
    double balance;

    Account(String holder, double opening) {   // same name as the class, no return type
        this.holder = holder;                   // this.field vs parameter
        this.balance = opening;
    }
}
```
- If you write **no** constructor, Java adds a **default no-arg constructor**. Once you write any constructor, the default one disappears.
- Constructors can be **overloaded**.
- `this(...)` calls another constructor of the same class (**constructor chaining**); it must be the **first statement**.
- Constructors are not inherited and cannot be `static`, `final` or `abstract`.

## Uses of this
1. `this.x` — the current object's field (when a parameter shadows it)
2. `this(...)` — call another constructor
3. `return this;` — enables method chaining (fluent APIs, builders)
4. pass the current object: `register(this)`

## Copy constructor
`Account(Account other) { this(other.holder, other.balance); }` — a clean way to copy objects.

## Examples

### Example 1: Overloaded constructors with this(...) chaining  ([`Example1.java`](Example1.java))

```java
class Motor {
    final String model;
    final double powerKw;
    final int poles;
    final double frequency;

    Motor(String model, double powerKw, int poles, double frequency) {
        this.model = model;
        this.powerKw = powerKw;
        this.poles = poles;
        this.frequency = frequency;
        System.out.println("  main constructor ran for " + model);
    }

    Motor(String model, double powerKw) { this(model, powerKw, 4, 50); }    // default 4 poles, 50 Hz

    Motor(String model) { this(model, 1.5); }

    Motor(Motor other) { this(other.model + "-copy", other.powerKw, other.poles, other.frequency); }  // copy constructor

    double syncSpeedRpm() { return 120 * frequency / poles; }

    @Override
    public String toString() {
        return String.format("%s %.1f kW, %d poles, %.0f Hz -> %.0f rpm", model, powerKw, poles, frequency, syncSpeedRpm());
    }
}

public class Example1 {
    public static void main(String[] args) {
        Motor a = new Motor("IM-A", 7.5, 2, 50);
        Motor b = new Motor("IM-B", 11);
        Motor c = new Motor("IM-C");
        Motor d = new Motor(b);
        for (Motor m : new Motor[] {a, b, c, d}) System.out.println(m);
    }
}
```

### Example 2: Returning this for method chaining  ([`Example2.java`](Example2.java))

```java
class Invoice {
    private final StringBuilder lines = new StringBuilder();
    private double total;
    private String customer = "walk-in";

    Invoice to(String customer) { this.customer = customer; return this; }

    Invoice add(String item, int qty, double rate) {
        lines.append(String.format("  %-18s %3d x %8.2f = %9.2f%n", item, qty, rate, qty * rate));
        total += qty * rate;
        return this;
    }

    Invoice discount(double percent) {
        double d = total * percent / 100;
        lines.append(String.format("  %-33s -%9.2f%n", "discount " + percent + "%", d));
        total -= d;
        return this;
    }

    void print() { System.out.printf("Invoice for %s%n%s  %-33s %10.2f%n", customer, lines, "TOTAL", total); }
}

public class Example2 {
    public static void main(String[] args) {
        new Invoice().to("Sharma Electricals")
                .add("Solar panel 540W", 6, 13_500)
                .add("Inverter 5 kW", 1, 48_000)
                .add("DC cable (m)", 40, 95)
                .discount(5)
                .print();
    }
}
```

### Example 3: The default constructor disappears once you write one  ([`Example3.java`](Example3.java))

```java
class Sensor {
    String tag;
    double value;
    // no constructor written -> Java provides Sensor() { }
}

class Meter {
    String id;

    Meter(String id) { this.id = id; }
    // now there is NO Meter() constructor; new Meter() would not compile
}

public class Example3 {
    public static void main(String[] args) {
        Sensor s = new Sensor();
        s.tag = "TEMP-1";
        System.out.println("sensor " + s.tag + " value " + s.value);
        Meter m = new Meter("EM-1001");
        System.out.println("meter " + m.id);
        // Meter bad = new Meter();   // error: constructor Meter in class Meter cannot be applied to given types
    }
}
```

## Practice

1. Write a `Time` class with constructors `(h, m, s)`, `(h, m)` and `(h)` chained with `this`.
2. Add a copy constructor to a `Point` class.
3. Make a fluent `EmailBuilder` with `to`, `subject`, `body` methods that return `this`.
4. Why must `this(...)` be the first statement in a constructor?

---

[⬅ Day 044](../Day-044-Classes-and-Objects/README.md) · [🏠 Home](../README.md) · [Day 046 ➡](../Day-046-static-Members-Static-and-Instance-Initializer-Blocks/README.md)
