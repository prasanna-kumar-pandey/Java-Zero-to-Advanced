# Day 079 · Method References and Built-in Functional Interfaces

_Functional Programming_

## Method references: shorter lambdas
| Kind | Syntax | Lambda equivalent |
|------|--------|-------------------|
| static method | `Integer::parseInt` | `s -> Integer.parseInt(s)` |
| instance method of a particular object | `System.out::println` | `x -> System.out.println(x)` |
| instance method of an arbitrary object | `String::toUpperCase` | `s -> s.toUpperCase()` |
| constructor | `ArrayList::new` | `() -> new ArrayList<>()` |

## java.util.function: the core interfaces
| Interface | Method | Shape |
|-----------|--------|-------|
| `Function<T, R>` | `R apply(T)` | transform |
| `BiFunction<T, U, R>` | `R apply(T, U)` | combine two |
| `UnaryOperator<T>` / `BinaryOperator<T>` | same type in and out | |
| `Predicate<T>` / `BiPredicate` | `boolean test(T)` | condition |
| `Consumer<T>` / `BiConsumer` | `void accept(T)` | side effect |
| `Supplier<T>` | `T get()` | produce |
| primitive versions | `IntPredicate`, `ToIntFunction`, `DoubleUnaryOperator`, `IntBinaryOperator`… | avoid boxing |

## Composition
`f.andThen(g)`, `f.compose(g)`, `Function.identity()`, `p.and(q)`, `p.or(q)`, `p.negate()`, `Predicate.not(p)`, `consumer.andThen(other)`.

## Examples

### Example 1: The four kinds of method references  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class Example1 {
    record Meter(String id) { }

    static boolean isValidId(String s) { return s.matches("EM-\\d{3}"); }

    public static void main(String[] args) {
        List<String> raw = List.of("em-101", "EM-202", "bad", "em-303");

        Function<String, String> upper = String::toUpperCase;             // arbitrary object
        Function<String, Meter> toMeter = Meter::new;                      // constructor
        Supplier<List<Meter>> newList = ArrayList::new;                    // constructor (no args)
        BiFunction<String, Integer, Character> charAt = String::charAt;    // arbitrary object, 2 params

        List<Meter> meters = newList.get();
        for (String s : raw) {
            String id = upper.apply(s);
            if (Example1.isValidId(id)) meters.add(toMeter.apply(id));          // static method used directly
        }
        meters.forEach(System.out::println);                               // particular object (System.out)
        System.out.println("charAt(\"Java\", 2) = " + charAt.apply("Java", 2));
        System.out.println("parse with Integer::parseInt: " + raw.stream().filter(s -> s.startsWith("em")).map(s -> s.substring(3)).map(Integer::parseInt).toList());
    }
}
```

### Example 2: Predicate, Function, Consumer and Supplier in action  ([`Example2.java`](Example2.java))

```java
import java.util.List;
import java.util.Random;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class Example2 {
    public static void main(String[] args) {
        Random rnd = new Random(11);
        Supplier<Double> voltageSensor = () -> 220 + rnd.nextDouble() * 30;
        Predicate<Double> tooHigh = v -> v > 242;
        Predicate<Double> tooLow = v -> v < 225;
        Predicate<Double> healthy = tooHigh.or(tooLow).negate();
        Function<Double, String> label = v -> String.format("%.1f V", v);
        UnaryOperator<Double> calibrate = v -> v * 0.995;
        BinaryOperator<Double> maxOp = BinaryOperator.maxBy(Double::compare);
        Consumer<String> log = msg -> System.out.println("[log] " + msg);
        Consumer<String> alarm = msg -> { if (msg.contains("ALARM")) System.out.println("      >>> notify operator"); };

        double max = 0;
        for (int i = 0; i < 6; i++) {
            double v = calibrate.apply(voltageSensor.get());
            max = maxOp.apply(max, v);
            log.andThen(alarm).accept(label.apply(v) + (healthy.test(v) ? " ok" : " ALARM"));
        }
        System.out.println("max reading " + label.apply(max));
        System.out.println("Predicate.not on a list: " + List.of("a", "", "b", " ").stream().filter(Predicate.not(String::isBlank)).toList());
    }
}
```

### Example 3: Composing functions into a pipeline  ([`Example3.java`](Example3.java))

```java
import java.util.List;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.IntPredicate;
import java.util.function.ToIntFunction;

public class Example3 {
    public static void main(String[] args) {
        Function<String, String> trim = String::strip;
        Function<String, String> lower = String::toLowerCase;
        Function<String, String> noSpaces = s -> s.replaceAll("\\s+", "-");
        Function<String, String> slug = trim.andThen(lower).andThen(noSpaces);
        System.out.println("slug: " + slug.apply("   Java Zero To Advanced  Course "));

        Function<Double, Double> addTax = x -> x * 1.18;
        Function<Double, Double> discount = x -> x - 100;
        System.out.println("discount then tax: " + addTax.compose(discount).apply(1000.0));
        System.out.println("tax then discount: " + addTax.andThen(discount).apply(1000.0));
        System.out.println("identity: " + Function.<String>identity().apply("same"));

        IntPredicate even = n -> n % 2 == 0;
        IntBinaryOperator gcd = (a, b) -> { while (b != 0) { int t = b; b = a % b; a = t; } return a; };
        ToIntFunction<String> len = String::length;
        System.out.println("even(10) " + even.test(10) + ", gcd(84, 36) " + gcd.applyAsInt(84, 36) + ", len " + List.of("abc", "de").stream().mapToInt(len).sum());
    }
}
```

## Practice

1. Replace three lambdas in your earlier code with method references.
2. Build a `Predicate<String>` for a valid username (length 4–12, letters and digits) by combining smaller predicates.
3. Use `Function.andThen` to build a temperature conversion pipeline C → K → display string.
4. Which functional interface fits: generating OTPs, checking eligibility, printing, converting units?

---

[⬅ Day 078](../Day-078-Lambda-Expressions/README.md) · [🏠 Home](../README.md) · [Day 080 ➡](../Day-080-The-Stream-API-Creating-Intermediate-and-Terminal-Operations/README.md)
