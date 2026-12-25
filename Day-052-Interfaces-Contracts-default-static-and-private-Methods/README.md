# Day 052 · Interfaces: Contracts, default, static and private Methods

_Object-Oriented Programming_

## An interface is a contract
```java
interface Chargeable {
    double MAX_VOLTAGE = 1000;                   // implicitly public static final
    void charge(double kWh);                     // implicitly public abstract
    default String status() { return "ready"; }  // Java 8: with a body, can be overridden
    static Chargeable none() { return k -> { }; }   // Java 8: utility method on the interface
    private void log(String m) { }               // Java 9: helper for default methods
}
class EV implements Chargeable, Comparable<EV> { ... }   // a class can implement MANY interfaces
```
- An interface can **extend** several interfaces.
- No constructors, no instance fields.
- The **diamond problem**: if two interfaces give the same default method, the class must override it and may choose `A.super.method()`.

## Functional interfaces
An interface with **exactly one abstract method** (`Runnable`, `Comparator`, `Predicate`) can be implemented with a **lambda**. Mark it with `@FunctionalInterface`.

## Marker interfaces
Interfaces with no methods that tag a class: `Serializable`, `Cloneable`, `RandomAccess`.

## Abstract class vs interface
| | Abstract class | Interface |
|--|----------------|-----------|
| inheritance | one | many |
| state (fields) | yes | constants only |
| constructors | yes | no |
| methods | any | abstract, default, static, private |
| relationship | IS-A (shared base) | CAN-DO (capability) |

## Examples

### Example 1: A class implementing several interfaces  ([`Example1.java`](Example1.java))

```java
interface Switchable {
    void turnOn();
    void turnOff();
    boolean isOn();
}

interface Metered {
    double energyKwh();
    default double costRs(double tariff) { return energyKwh() * tariff; }
}

interface Dimmable extends Switchable {             // interfaces can extend interfaces
    void setLevel(int percent);
}

class SmartLamp implements Dimmable, Metered {
    private boolean on;
    private int level = 100;
    private double kwh;
    private final double watts;

    SmartLamp(double watts) { this.watts = watts; }

    public void turnOn() { on = true; }
    public void turnOff() { on = false; }
    public boolean isOn() { return on; }
    public void setLevel(int percent) { level = Math.max(0, Math.min(100, percent)); }
    public double energyKwh() { return kwh; }

    void run(double hours) { if (on) kwh += watts * level / 100.0 * hours / 1000; }
}

public class Example1 {
    public static void main(String[] args) {
        SmartLamp lamp = new SmartLamp(12);
        lamp.turnOn();
        lamp.run(5);
        lamp.setLevel(40);
        lamp.run(10);
        lamp.turnOff();
        lamp.run(8);
        System.out.printf("energy %.3f kWh, cost Rs %.2f%n", lamp.energyKwh(), lamp.costRs(7.5));

        Switchable s = lamp;                      // use it through any of its interfaces
        Metered m = lamp;
        System.out.println("on? " + s.isOn() + ", metered " + m.energyKwh() + ", Dimmable? " + (lamp instanceof Dimmable));
    }
}
```

### Example 2: default, static and private interface methods and the diamond problem  ([`Example2.java`](Example2.java))

```java
interface Logger {
    default void log(String msg) { System.out.println(prefix() + msg); }
    private String prefix() { return "[LOG] "; }                 // private helper (Java 9)
    static Logger console() { return new Logger() { }; }        // static factory
}

interface Auditor {
    default void log(String msg) { System.out.println("[AUDIT] " + msg); }
}

class PaymentService implements Logger, Auditor {
    @Override
    public void log(String msg) {               // two defaults clash: we must override
        Logger.super.log(msg);                  // and may call either one
        Auditor.super.log(msg);
    }

    void pay(String who, double amount) { log("paid Rs " + amount + " to " + who); }
}

public class Example2 {
    public static void main(String[] args) {
        Logger.console().log("system started");
        new PaymentService().pay("Electricity Board", 2_430.0);
    }
}
```

### Example 3: A custom functional interface with lambdas  ([`Example3.java`](Example3.java))

```java
@FunctionalInterface
interface TariffRule {
    double bill(double units);

    default TariffRule plusFixedCharge(double fixed) { return u -> bill(u) + fixed; }    // combine behaviour
}

public class Example3 {
    public static void main(String[] args) {
        TariffRule flat = units -> units * 6.5;
        TariffRule slab = units -> {
            double b = 0;
            b += Math.min(units, 100) * 3.0;
            if (units > 100) b += (Math.min(units, 300) - 100) * 5.5;
            if (units > 300) b += (units - 300) * 7.8;
            return b;
        };
        TariffRule slabWithFixed = slab.plusFixedCharge(120);

        for (double u : new double[] {80, 250, 520}) {
            System.out.printf("%5.0f units: flat %8.2f | slab %8.2f | slab + fixed %8.2f%n", u, flat.bill(u), slab.bill(u), slabWithFixed.bill(u));
        }
    }
}
```

## Practice

1. Create interfaces `Flyable` and `Swimmable` and a `Duck` that implements both.
2. Add a default method `describe()` to an interface and override it in one class only.
3. Write a `@FunctionalInterface Validator` and implement three rules with lambdas.
4. When would you choose an abstract class over an interface?

---

[⬅ Day 051](../Day-051-Abstract-Classes/README.md) · [🏠 Home](../README.md) · [Day 053 ➡](../Day-053-The-final-Keyword-and-Effectively-Final/README.md)
