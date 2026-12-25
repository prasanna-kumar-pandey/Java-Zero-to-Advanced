# Day 058 · Sealed Classes and Interfaces (Java 17)

_Object-Oriented Programming_

## Controlling who can extend
```java
sealed interface Shape permits Circle, Square, Triangle { }
final class Circle implements Shape { ... }
record Square(double side) implements Shape { }       // records are implicitly final
non-sealed class Triangle implements Shape { ... }     // open again for further extension
```
- Every permitted subclass must be `final`, `sealed` or `non-sealed`.
- The compiler knows **all** subtypes → a `switch` over a sealed type is **exhaustive without `default`**. Adding a new subtype later turns every incomplete switch into a compile error — the compiler finds every place you need to update.

## Algebraic data types
Sealed interfaces + records = a clean way to model "one of these shapes of data":
```java
sealed interface Result permits Ok, Err { }
record Ok(double value) implements Result { }
record Err(String message) implements Result { }
```
Common for parsers, expression trees, events, commands and API responses.

## Examples

### Example 1: A sealed hierarchy with an exhaustive switch  ([`Example1.java`](Example1.java))

```java
sealed interface Payment permits Upi, Card, Cash { }
record Upi(String vpa, double amount) implements Payment { }
record Card(String last4, double amount, boolean international) implements Payment { }
record Cash(double amount) implements Payment { }

public class Example1 {
    static double fee(Payment p) {
        return switch (p) {                       // no default: the compiler knows every case
            case Upi u -> 0;
            case Card c when c.international() -> c.amount() * 0.035;
            case Card c -> c.amount() * 0.018;
            case Cash c -> c.amount() > 200_000 ? Double.NaN : 0;   // cash limit
        };
    }

    static String describe(Payment p) {
        return switch (p) {
            case Upi(String vpa, double amt) -> "UPI " + vpa + " Rs " + amt;
            case Card(String l4, double amt, boolean intl) -> "card *" + l4 + (intl ? " (intl)" : "") + " Rs " + amt;
            case Cash(double amt) -> "cash Rs " + amt;
        };
    }

    public static void main(String[] args) {
        Payment[] payments = {new Upi("shop@okbank", 1250), new Card("4821", 18_000, false), new Card("9913", 18_000, true), new Cash(500)};
        for (Payment p : payments) System.out.printf("%-34s fee Rs %.2f%n", describe(p), fee(p));
    }
}
```

### Example 2: An expression tree evaluated with sealed types and records  ([`Example2.java`](Example2.java))

```java
sealed interface Expr permits Num, Add, Mul, Neg, Var { }
record Num(double value) implements Expr { }
record Add(Expr left, Expr right) implements Expr { }
record Mul(Expr left, Expr right) implements Expr { }
record Neg(Expr inner) implements Expr { }
record Var(String name) implements Expr { }

public class Example2 {
    static double eval(Expr e, double x) {
        return switch (e) {
            case Num n -> n.value();
            case Var v -> x;
            case Add(Expr l, Expr r) -> eval(l, x) + eval(r, x);
            case Mul(Expr l, Expr r) -> eval(l, x) * eval(r, x);
            case Neg(Expr in) -> -eval(in, x);
        };
    }

    static String show(Expr e) {
        return switch (e) {
            case Num n -> String.valueOf(n.value());
            case Var v -> v.name();
            case Add a -> "(" + show(a.left()) + " + " + show(a.right()) + ")";
            case Mul m -> show(m.left()) + " * " + show(m.right());
            case Neg n -> "-" + show(n.inner());
        };
    }

    public static void main(String[] args) {
        Expr p = new Add(new Mul(new Num(3), new Mul(new Var("x"), new Var("x"))), new Add(new Mul(new Num(2), new Var("x")), new Neg(new Num(5))));
        System.out.println("p(x) = " + show(p));
        for (double x : new double[] {0, 1, 2.5}) System.out.println("p(" + x + ") = " + eval(p, x));
    }
}
```

### Example 3: sealed, final and non-sealed subclasses  ([`Example3.java`](Example3.java))

```java
sealed abstract class Vehicle permits Car, Truck, Bike {
    abstract int wheels();
}
final class Car extends Vehicle { int wheels() { return 4; } }
sealed class Truck extends Vehicle permits TipperTruck { int wheels() { return 6; } }
final class TipperTruck extends Truck { @Override int wheels() { return 10; } }
non-sealed class Bike extends Vehicle { int wheels() { return 2; } }
class ElectricBike extends Bike { }                     // allowed: Bike is non-sealed

public class Example3 {
    public static void main(String[] args) {
        Vehicle[] vs = {new Car(), new Truck(), new TipperTruck(), new Bike(), new ElectricBike()};
        for (Vehicle v : vs) System.out.println(v.getClass().getSimpleName() + ": " + v.wheels() + " wheels");
        System.out.print("permitted subclasses of Vehicle:");
        for (Class<?> c : Vehicle.class.getPermittedSubclasses()) System.out.print(" " + c.getSimpleName());
        System.out.println();
    }
}
```

## Practice

1. Model `sealed interface Shape permits Circle, Rectangle, Triangle` with records and compute areas with a switch.
2. Add a new record to the sealed interface and see which switches stop compiling.
3. Model API responses: `Success(data)`, `NotFound(id)`, `Failure(code, message)`.
4. What is the difference between `final`, `sealed` and `non-sealed`?

---

[⬅ Day 057](../Day-057-Records-Java-16/README.md) · [🏠 Home](../README.md) · [Day 059 ➡](../Day-059-Immutability-Composition-and-Object-Relationships/README.md)
