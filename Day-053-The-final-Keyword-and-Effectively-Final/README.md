# Day 053 · The final Keyword and Effectively Final

_Object-Oriented Programming_

## final in three places
| Where | Meaning |
|-------|---------|
| `final` variable | assigned **once** (constants, parameters, locals) |
| `final` method | cannot be **overridden** |
| `final` class | cannot be **extended** (`String`, `Integer`, `Math`) |

## final variables
- `static final double G = 9.81;` — a constant (UPPER_SNAKE_CASE).
- A `final` instance field must be assigned exactly once — in its declaration, an initializer block or **every** constructor (a *blank final*).
- `final` on a reference means the **reference** cannot change; the object itself can still be modified (`final List<String> list` can still `add`).

## Effectively final
A local variable that is never reassigned after initialization. Lambdas and anonymous/local classes can only use locals that are final or effectively final.

## Examples

### Example 1: final variables, blank finals and final references  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.List;

class Grid {
    static final double NOMINAL_FREQUENCY = 50.0;     // constant
    final String region;                              // blank final: set in the constructor
    final List<String> substations = new ArrayList<>();

    Grid(String region) { this.region = region; }
}

public class Example1 {
    public static void main(String[] args) {
        Grid g = new Grid("Northern");
        g.substations.add("Panipat 400 kV");            // the list object can change
        g.substations.add("Kurukshetra 220 kV");
        // g.region = "Southern";        error: cannot assign a value to final variable region
        // g.substations = new ArrayList<>();   error: the reference is final
        System.out.println(g.region + " grid at " + Grid.NOMINAL_FREQUENCY + " Hz: " + g.substations);

        final int limit = 3;
        // limit = 4;   error
        List<String> fixed = List.of("a", "b");        // truly unmodifiable list
        try { fixed.add("c"); } catch (UnsupportedOperationException e) { System.out.println("List.of is unmodifiable; limit = " + limit); }
    }
}
```

### Example 2: final methods and final classes  ([`Example2.java`](Example2.java))

```java
class SafetyController {
    final boolean tripRequired(double currentA, double ratedA) {    // subclasses must not weaken this
        return currentA > 1.25 * ratedA;
    }

    String name() { return "basic"; }
}

class SmartController extends SafetyController {
    @Override String name() { return "smart"; }
    // boolean tripRequired(double c, double r) { return false; }   error: overridden method is final
}

final class FirmwareVersion {                       // nobody can subclass it
    private final int major, minor;
    FirmwareVersion(int major, int minor) { this.major = major; this.minor = minor; }
    @Override public String toString() { return major + "." + minor; }
}
// class Hacked extends FirmwareVersion { }   error: cannot inherit from final FirmwareVersion

public class Example2 {
    public static void main(String[] args) {
        SafetyController c = new SmartController();
        System.out.println(c.name() + " controller, trip at 70 A on 50 A rating? " + c.tripRequired(70, 50));
        System.out.println("firmware " + new FirmwareVersion(3, 2) + ", String is final? "
                + java.lang.reflect.Modifier.isFinal(String.class.getModifiers()));
    }
}
```

### Example 3: Effectively final variables in lambdas  ([`Example3.java`](Example3.java))

```java
import java.util.List;

public class Example3 {
    public static void main(String[] args) {
        double threshold = 253.0;                         // 230 V + 10%, effectively final (never reassigned)
        List<Double> readings = List.of(229.0, 255.1, 241.7, 262.4, 230.2);
        readings.stream().filter(v -> v > threshold).forEach(v -> System.out.println("over-voltage: " + v));

        int count = 0;
        for (double v : readings) if (v > threshold) count++;     // counting needs a normal loop:
        // readings.forEach(v -> { if (v > threshold) count++; });   error: count must be effectively final
        System.out.println(count + " readings above " + threshold);

        int[] box = {0};                                  // workaround: mutate an object, not the variable
        readings.forEach(v -> { if (v > threshold) box[0]++; });
        System.out.println("counted with an array box: " + box[0]);
    }
}
```

## Practice

1. Declare physical constants (speed of light, electron charge) as `static final`.
2. Make a class with a blank final field set differently by two constructors.
3. Why is `String` final? Give two reasons.
4. Write a lambda that uses a local variable, then try to change that variable afterwards.

---

[⬅ Day 052](../Day-052-Interfaces-Contracts-default-static-and-private-Methods/README.md) · [🏠 Home](../README.md) · [Day 054 ➡](../Day-054-The-Object-Class-toString-equals-and-hashCode/README.md)
