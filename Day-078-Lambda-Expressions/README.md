# Day 078 · Lambda Expressions

_Functional Programming_

## A lambda is an anonymous function
```java
(int a, int b) -> { return a + b; }   // full form
(a, b) -> a + b                        // types inferred, expression body
x -> x * x                             // one parameter: no parentheses needed
() -> System.out.println("hi")         // no parameters
```
A lambda implements a **functional interface** (exactly one abstract method). Its type comes from the context: `Comparator<String> c = (a, b) -> a.length() - b.length();`

## Rules
- Can use **effectively final** local variables of the enclosing method (captures their values).
- `this` inside a lambda means the enclosing object (unlike an anonymous class).
- Cannot declare a local variable with the same name as an enclosing local.
- Checked exceptions: only if the interface method declares them.

## Where lambdas shine
Sorting (`list.sort((a, b) -> ...)`), iterating (`list.forEach(x -> ...)`), filtering (`removeIf`), callbacks, threads (`new Thread(() -> ...)`), strategies, and streams.

## Examples

### Example 1: From anonymous class to lambda  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        List<String> feeders = new ArrayList<>(List.of("Industrial-3", "Rural-12", "City-1", "Hospital"));

        feeders.sort(new Comparator<String>() {                 // before Java 8
            @Override public int compare(String a, String b) { return Integer.compare(a.length(), b.length()); }
        });
        System.out.println("anonymous class : " + feeders);

        feeders.sort((a, b) -> b.compareTo(a));                 // lambda
        System.out.println("lambda (desc)   : " + feeders);

        feeders.sort(Comparator.comparing(String::length));     // method reference + helper
        System.out.println("comparing(...)  : " + feeders);

        Runnable greet = () -> System.out.println("Runnable lambda says hello");
        greet.run();
        new Thread(() -> System.out.println("lambda running in thread " + Thread.currentThread().getName())).start();
    }
}
```

### Example 2: Lambdas with different shapes and capturing variables  ([`Example2.java`](Example2.java))

```java
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class Example2 {
    interface TriFunction<A, B, C, R> { R apply(A a, B b, C c); }

    public static void main(String[] args) {
        double tariff = 7.25;                                       // captured (effectively final)
        Function<Double, Double> bill = units -> units * tariff;
        BiFunction<Double, Double, Double> power = (v, i) -> v * i;
        Supplier<String> stamp = () -> "generated at T+" + System.nanoTime() % 1000;
        TriFunction<Double, Double, Double, Double> threePhase = (vl, il, pf) -> {
            double p = Math.sqrt(3) * vl * il * pf;                  // block body with return
            return Math.round(p) / 1000.0;
        };

        System.out.println("bill for 320 units = " + bill.apply(320.0));
        System.out.println("power 230 V x 12 A = " + power.apply(230.0, 12.0) + " W");
        System.out.println("three-phase 415 V, 30 A, 0.85 = " + threePhase.apply(415.0, 30.0, 0.85) + " kW");
        System.out.println(stamp.get().startsWith("generated") ? "supplier works" : "?");
    }
}
```

### Example 3: Passing behaviour as a parameter (strategy with lambdas)  ([`Example3.java`](Example3.java))

```java
import java.util.List;
import java.util.function.DoubleUnaryOperator;

public class Example3 {
    static double integrate(DoubleUnaryOperator f, double a, double b, int n) {   // trapezoidal rule
        double h = (b - a) / n, sum = (f.applyAsDouble(a) + f.applyAsDouble(b)) / 2;
        for (int i = 1; i < n; i++) sum += f.applyAsDouble(a + i * h);
        return sum * h;
    }

    record Signal(String name, DoubleUnaryOperator fn) { }

    public static void main(String[] args) {
        List<Signal> signals = List.of(
            new Signal("x^2", x -> x * x),
            new Signal("sin(x)", Math::sin),
            new Signal("rectified sine |sin(100 pi t)|", t -> Math.abs(Math.sin(100 * Math.PI * t))));
        System.out.printf("integral of %s over [0, 3]    = %.5f%n", signals.get(0).name(), integrate(signals.get(0).fn(), 0, 3, 1000));
        System.out.printf("integral of %s over [0, pi] = %.5f%n", signals.get(1).name(), integrate(signals.get(1).fn(), 0, Math.PI, 1000));
        double avg = integrate(signals.get(2).fn(), 0, 0.02, 10_000) / 0.02;
        System.out.printf("average of %s = %.4f (theory 2/pi = %.4f)%n", signals.get(2).name(), avg, 2 / Math.PI);
    }
}
```

## Practice

1. Sort a list of products by price with a lambda, then by name.
2. Write a lambda that checks whether a number is prime and use it in `removeIf`.
3. Write `static void repeat(int n, Runnable r)` and call it with a lambda.
4. Try to modify a captured local variable inside a lambda and read the error.

---

[⬅ Day 077](../Day-077-Practice-Day-Collections-Problems/README.md) · [🏠 Home](../README.md) · [Day 079 ➡](../Day-079-Method-References-and-Built-in-Functional-Interfaces/README.md)
