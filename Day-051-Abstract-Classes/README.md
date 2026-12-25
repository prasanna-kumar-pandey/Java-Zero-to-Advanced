# Day 051 · Abstract Classes

_Object-Oriented Programming_

## abstract class: a partial blueprint
```java
abstract class Shape {
    abstract double area();                    // no body: subclasses MUST implement
    void print() { System.out.println(area()); }   // concrete method, shared
}
```
- Cannot be instantiated (`new Shape()` is an error), but can have constructors (called via `super`), fields, static and concrete methods.
- A class with at least one abstract method must be abstract.
- A concrete subclass must implement all abstract methods (or be abstract too).

## Template method pattern
The abstract class defines the **steps** of an algorithm (a final method); subclasses fill in the variable steps. Example: `process()` = `read() → validate() → compute() → save()`.

## Abstract class vs interface (short)
Use an abstract class when subclasses share **state and code**; use an interface to define a **capability** that unrelated classes can have.

## Examples

### Example 1: Abstract class with abstract and concrete methods  ([`Example1.java`](Example1.java))

```java
abstract class PowerPlant {
    private final String name;
    protected final double capacityMw;

    protected PowerPlant(String name, double capacityMw) { this.name = name; this.capacityMw = capacityMw; }

    abstract double capacityFactor();               // each type decides
    abstract double co2TonnesPerMwh();

    double annualEnergyMwh() { return capacityMw * capacityFactor() * 8760; }   // shared code

    final String summary() {
        return String.format("%-16s %6.0f MW  CF %4.0f%%  %,10.0f MWh/yr  CO2 %,9.0f t", name, capacityMw,
                capacityFactor() * 100, annualEnergyMwh(), annualEnergyMwh() * co2TonnesPerMwh());
    }
}

class CoalPlant extends PowerPlant {
    CoalPlant(String n, double mw) { super(n, mw); }
    double capacityFactor() { return 0.62; }
    double co2TonnesPerMwh() { return 0.95; }
}

class SolarPark extends PowerPlant {
    SolarPark(String n, double mw) { super(n, mw); }
    double capacityFactor() { return 0.21; }
    double co2TonnesPerMwh() { return 0; }
}

class HydroPlant extends PowerPlant {
    private final boolean monsoonYear;
    HydroPlant(String n, double mw, boolean monsoonYear) { super(n, mw); this.monsoonYear = monsoonYear; }
    double capacityFactor() { return monsoonYear ? 0.48 : 0.36; }
    double co2TonnesPerMwh() { return 0.01; }
}

public class Example1 {
    public static void main(String[] args) {
        PowerPlant[] fleet = {new CoalPlant("Thermal Unit 5", 500), new SolarPark("Desert Solar", 300), new HydroPlant("Valley Hydro", 240, true)};
        for (PowerPlant p : fleet) System.out.println(p.summary());
        // PowerPlant p = new PowerPlant("x", 1);   error: PowerPlant is abstract; cannot be instantiated
    }
}
```

### Example 2: The template method pattern  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.List;

abstract class DataImporter {
    final void run(String source) {                         // the fixed algorithm
        List<String> raw = read(source);
        List<double[]> rows = new ArrayList<>();
        for (String line : raw) {
            if (isValid(line)) rows.add(parse(line));
            else System.out.println("  skipped bad line: " + line);
        }
        report(rows);
    }

    protected abstract List<String> read(String source);
    protected abstract double[] parse(String line);

    protected boolean isValid(String line) { return !line.isBlank(); }        // hook with a default

    protected void report(List<double[]> rows) {
        double sum = 0;
        for (double[] r : rows) sum += r[r.length - 1];
        System.out.printf("  %s: %d rows, total %.1f%n", getClass().getSimpleName(), rows.size(), sum);
    }
}

class CsvImporter extends DataImporter {
    protected List<String> read(String source) { return List.of(source.split("\n")); }
    protected double[] parse(String line) {
        String[] p = line.split(",");
        return new double[] {Double.parseDouble(p[0]), Double.parseDouble(p[1])};
    }
    @Override protected boolean isValid(String line) { return line.matches("[\\d.]+,[\\d.]+"); }
}

class FixedWidthImporter extends DataImporter {
    protected List<String> read(String source) { return List.of(source.split("\n")); }
    protected double[] parse(String line) { return new double[] {Double.parseDouble(line.substring(0, 5).trim()), Double.parseDouble(line.substring(5).trim())}; }
}

public class Example2 {
    public static void main(String[] args) {
        new CsvImporter().run("1,230.5\n2,229.8\noops\n3,231.0");
        new FixedWidthImporter().run("   10   12.5\n   20   15.0");
    }
}
```

### Example 3: Abstract class constructors and partial implementations  ([`Example3.java`](Example3.java))

```java
abstract class Account {
    private static int counter = 0;
    protected final String id;
    protected double balance;

    protected Account(String prefix, double opening) {
        id = prefix + "-" + (++counter);
        balance = opening;
    }

    abstract double monthlyInterestRate();

    void applyInterest() { balance += balance * monthlyInterestRate(); }

    @Override
    public String toString() { return String.format("%s %.2f", id, balance); }
}

abstract class DepositAccount extends Account {          // still abstract: adds code, leaves a method open
    protected DepositAccount(String p, double o) { super(p, o); }
    void deposit(double x) { balance += x; }
}

class Savings extends DepositAccount {
    Savings(double o) { super("SAV", o); }
    double monthlyInterestRate() { return 0.035 / 12; }
}

class FixedDeposit extends Account {
    FixedDeposit(double o) { super("FD", o); }
    double monthlyInterestRate() { return 0.072 / 12; }
}

public class Example3 {
    public static void main(String[] args) {
        Savings s = new Savings(20_000);
        s.deposit(5_000);
        FixedDeposit fd = new FixedDeposit(100_000);
        for (int month = 0; month < 12; month++) { s.applyInterest(); fd.applyInterest(); }
        System.out.println("after a year: " + s + " | " + fd);
    }
}
```

## Practice

1. Create an abstract `Employee` with abstract `pay()` and subclasses `FullTime`, `PartTime`, `Contractor`.
2. Write a template method `cookRecipe()` with abstract steps.
3. Can an abstract class have a `main` method? Try it.
4. Can an abstract method be `private` or `static`? Why not?

---

[⬅ Day 050](../Day-050-Method-Overriding-and-Polymorphism/README.md) · [🏠 Home](../README.md) · [Day 052 ➡](../Day-052-Interfaces-Contracts-default-static-and-private-Methods/README.md)
