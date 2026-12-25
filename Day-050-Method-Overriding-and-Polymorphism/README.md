# Day 050 · Method Overriding and Polymorphism

_Object-Oriented Programming_

## Overriding
A subclass gives its own version of an inherited method with the **same signature**:
- Use **`@Override`** — the compiler then checks that you really override something.
- The access can be **wider**, not narrower (`protected` → `public` ok).
- The return type may be a **subtype** (covariant return).
- It cannot throw broader **checked** exceptions.
- `static`, `private` and `final` methods are not overridden (static ones are *hidden*).

## Polymorphism
| | Compile-time (static) | Run-time (dynamic) |
|--|----------------------|--------------------|
| mechanism | overloading | overriding |
| decided by | the compiler, from declared types | the JVM, from the **actual object** |

```java
Shape s = new Circle(2);   // upcasting (automatic)
s.area();                  // Circle's area() runs: dynamic method dispatch
```

## Downcasting and instanceof
```java
if (s instanceof Circle c) {     // pattern matching (Java 16): test + cast + variable
    c.radius();
}
```
A wrong cast throws `ClassCastException`.

## Examples

### Example 1: Dynamic method dispatch: one loop, many behaviours  ([`Example1.java`](Example1.java))

```java
class Load {
    protected final String name;
    protected final double ratedKw;

    Load(String name, double ratedKw) { this.name = name; this.ratedKw = ratedKw; }

    double powerAt(double hour) { return ratedKw; }              // constant by default

    String kind() { return "constant"; }
}

class LightingLoad extends Load {
    LightingLoad(String n, double kw) { super(n, kw); }
    @Override double powerAt(double hour) { return hour >= 18 || hour < 6 ? ratedKw : 0.1 * ratedKw; }
    @Override String kind() { return "lighting"; }
}

class MotorLoad extends Load {
    MotorLoad(String n, double kw) { super(n, kw); }
    @Override double powerAt(double hour) { return hour >= 9 && hour < 17 ? ratedKw / 0.88 : 0; }  // efficiency 88%
    @Override String kind() { return "motor"; }
}

class SolarCharger extends Load {
    SolarCharger(String n, double kw) { super(n, kw); }
    @Override double powerAt(double hour) { return hour >= 7 && hour <= 17 ? -ratedKw * Math.sin(Math.PI * (hour - 7) / 10) : 0; }
    @Override String kind() { return "generation"; }
}

public class Example1 {
    public static void main(String[] args) {
        Load[] loads = {new Load("Server room", 4), new LightingLoad("Street lights", 6),
                        new MotorLoad("Workshop lathe", 7.5), new SolarCharger("Rooftop PV", 10)};
        for (int hour : new int[] {3, 12, 20}) {
            double total = 0;
            StringBuilder sb = new StringBuilder();
            for (Load l : loads) {                       // l.powerAt picks the right override at run time
                double p = l.powerAt(hour);
                total += p;
                sb.append(String.format("%s(%s)=%.1f  ", l.name, l.kind(), p));
            }
            System.out.printf("%02d:00 net %.2f kW | %s%n", hour, total, sb);
        }
    }
}
```

### Example 2: Upcasting, downcasting and pattern matching with instanceof  ([`Example2.java`](Example2.java))

```java
class Animal { String sound() { return "..."; } }
class Dog extends Animal { @Override String sound() { return "woof"; } void fetch() { System.out.println("  dog fetches the ball"); } }
class Cat extends Animal { @Override String sound() { return "meow"; } void climb() { System.out.println("  cat climbs the tree"); } }

public class Example2 {
    public static void main(String[] args) {
        Animal[] zoo = {new Dog(), new Cat(), new Animal()};
        for (Animal a : zoo) {
            System.out.println(a.getClass().getSimpleName() + " says " + a.sound());
            if (a instanceof Dog d) d.fetch();                 // test and cast in one step
            else if (a instanceof Cat c) c.climb();
        }
        Animal a = new Cat();
        try {
            Dog wrong = (Dog) a;                               // compiles, fails at run time
            wrong.fetch();
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage().split(" \\(")[0]);
        }
    }
}
```

### Example 3: Overriding rules: covariant return, wider access, static hiding  ([`Example3.java`](Example3.java))

```java
class Report {
    Report copy() { return new Report(); }
    protected String title() { return "Report"; }
    static String category() { return "generic"; }
}

class EnergyReport extends Report {
    @Override
    EnergyReport copy() { return new EnergyReport(); }           // covariant return type

    @Override
    public String title() { return "Energy Report"; }             // wider access is allowed

    static String category() { return "energy"; }                 // HIDES, does not override
}

public class Example3 {
    public static void main(String[] args) {
        Report r = new EnergyReport();
        System.out.println("title(): " + r.title());
        System.out.println("copy() class: " + r.copy().getClass().getSimpleName());
        System.out.println("Report.category(): " + Report.category() + ", EnergyReport.category(): " + EnergyReport.category());
        EnergyReport e = new EnergyReport().copy();                  // no cast needed thanks to covariance
        System.out.println("copy without cast: " + e.title());
    }
}
```

## Practice

1. Create `Payment → UpiPayment, CardPayment, CashPayment`, each overriding `process(amount)`, and process a mixed array.
2. Try reducing the access of an overridden method from public to private. Read the compiler error.
3. Use `instanceof` pattern matching to count dogs and cats in an `Animal[]`.
4. Explain the difference between overloading and overriding with one example each.

---

[⬅ Day 049](../Day-049-Inheritance-and-super/README.md) · [🏠 Home](../README.md) · [Day 051 ➡](../Day-051-Abstract-Classes/README.md)
