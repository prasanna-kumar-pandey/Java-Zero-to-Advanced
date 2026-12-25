# Day 056 · Enums

_Object-Oriented Programming_

## A fixed set of named constants
```java
enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }
Day d = Day.SAT;
```
Enums are full classes:
- `values()`, `valueOf("SAT")`, `name()`, `ordinal()`, `compareTo`.
- Can have **fields, constructors (private), methods**, and implement interfaces.
- Each constant can **override** a method (constant-specific bodies).
- Work in `switch` (exhaustive switch expressions need no `default` if all constants are covered).
- Are type-safe (no "magic numbers") and singletons (compare with `==`).

## EnumMap and EnumSet
Very fast collections keyed by enum constants: `new EnumMap<>(Day.class)`, `EnumSet.of(SAT, SUN)`, `EnumSet.range(MON, FRI)`.

## Examples

### Example 1: An enum with fields, a constructor and methods  ([`Example1.java`](Example1.java))

```java
enum Tariff {
    DOMESTIC("Domestic", 4.5, 100),
    COMMERCIAL("Commercial", 7.8, 250),
    INDUSTRIAL("Industrial", 6.9, 1200),
    AGRICULTURE("Agriculture", 1.2, 0);

    private final String label;
    private final double ratePerUnit;
    private final double fixedCharge;

    Tariff(String label, double rate, double fixed) {        // enum constructors are always private
        this.label = label;
        this.ratePerUnit = rate;
        this.fixedCharge = fixed;
    }

    double bill(double units) { return fixedCharge + units * ratePerUnit; }

    String label() { return label; }
}

public class Example1 {
    public static void main(String[] args) {
        for (Tariff t : Tariff.values())
            System.out.printf("%d %-11s %-12s 500 units -> Rs %,9.2f%n", t.ordinal(), t, t.label(), t.bill(500));
        Tariff t = Tariff.valueOf("COMMERCIAL");
        System.out.println("valueOf: " + t + ", name() " + t.name() + ", same object? " + (t == Tariff.COMMERCIAL));
        try { Tariff.valueOf("Hostel"); } catch (IllegalArgumentException e) { System.out.println("bad name: " + e.getMessage()); }
    }
}
```

### Example 2: Constant-specific methods and an exhaustive switch  ([`Example2.java`](Example2.java))

```java
enum Operation {
    ADD("+") { double apply(double a, double b) { return a + b; } },
    SUBTRACT("-") { double apply(double a, double b) { return a - b; } },
    MULTIPLY("*") { double apply(double a, double b) { return a * b; } },
    DIVIDE("/") { double apply(double a, double b) { return a / b; } };

    final String symbol;
    Operation(String s) { symbol = s; }
    abstract double apply(double a, double b);         // every constant must implement it
}

enum TrafficLight { RED, YELLOW, GREEN }

public class Example2 {
    static TrafficLight next(TrafficLight l) {
        return switch (l) {                             // covers every constant: no default needed
            case RED -> TrafficLight.GREEN;
            case GREEN -> TrafficLight.YELLOW;
            case YELLOW -> TrafficLight.RED;
        };
    }

    public static void main(String[] args) {
        for (Operation op : Operation.values()) System.out.println("12 " + op.symbol + " 4 = " + op.apply(12, 4));
        TrafficLight l = TrafficLight.RED;
        StringBuilder cycle = new StringBuilder();
        for (int i = 0; i < 5; i++) { cycle.append(l).append(" -> "); l = next(l); }
        System.out.println(cycle.append(l));
    }
}
```

### Example 3: EnumMap and EnumSet  ([`Example3.java`](Example3.java))

```java
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;

enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

public class Example3 {
    public static void main(String[] args) {
        Map<Day, Double> energy = new EnumMap<>(Day.class);
        double[] kwh = {42.1, 39.8, 44.6, 41.0, 38.2, 21.5, 18.9};
        for (Day d : Day.values()) energy.put(d, kwh[d.ordinal()]);
        System.out.println("EnumMap (always in enum order): " + energy);

        EnumSet<Day> weekend = EnumSet.of(Day.SAT, Day.SUN);
        EnumSet<Day> weekdays = EnumSet.complementOf(weekend);
        EnumSet<Day> midweek = EnumSet.range(Day.TUE, Day.THU);
        double weekdayTotal = 0;
        for (Day d : weekdays) weekdayTotal += energy.get(d);
        System.out.println("weekdays " + weekdays + " total " + String.format("%.1f", weekdayTotal) + " kWh");
        System.out.println("midweek " + midweek + ", is SAT a weekend? " + weekend.contains(Day.SAT));
    }
}
```

## Practice

1. Create an enum `Planet` with mass and radius and a method `surfaceGravity()`.
2. Make an enum `Grade` with a minimum percentage and a static method `of(double percent)`.
3. Use an `EnumMap<Status, Integer>` to count orders by status.
4. Why is an enum a good way to implement a singleton?

---

[⬅ Day 055](../Day-055-Nested-Inner-Local-and-Anonymous-Classes/README.md) · [🏠 Home](../README.md) · [Day 057 ➡](../Day-057-Records-Java-16/README.md)
