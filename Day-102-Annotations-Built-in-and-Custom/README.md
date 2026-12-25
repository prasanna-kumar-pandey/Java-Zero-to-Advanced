# Day 102 · Annotations: Built-in and Custom

_Advanced Java_

## Metadata on code
Annotations attach information to classes, methods, fields and parameters. They don't change code by themselves; the **compiler**, **tools** or the **program at run time** (reflection) read them.

## Built-in annotations
| Annotation | Purpose |
|------------|---------|
| `@Override` | compiler checks a method really overrides |
| `@Deprecated(since, forRemoval)` | warns users of old APIs |
| `@SuppressWarnings("unchecked")` | silence a specific warning |
| `@FunctionalInterface` | compiler checks exactly one abstract method |
| `@SafeVarargs` | promise that a generic varargs method is safe |

## Custom annotations
```java
@Retention(RetentionPolicy.RUNTIME)   // SOURCE, CLASS (default) or RUNTIME
@Target(ElementType.METHOD)           // where it may be used
@interface Command {
    String name();                    // element (looks like a method)
    String help() default "";         // with a default
}
```
Element types: primitives, String, Class, enums, other annotations and arrays of these. A single element named `value` can be written without its name: `@Range(5)`.

Frameworks are built on annotations: JUnit (`@Test`), Spring (`@Autowired`, `@GetMapping`), JPA (`@Entity`, `@Column`), Lombok (`@Getter`).

## Examples

### Example 1: Built-in annotations and what the compiler does with them  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example1 {
    @FunctionalInterface
    interface Converter { double convert(double x); }

    static class OldMeter {
        @Deprecated(since = "2.0", forRemoval = true)
        double readKwh() { return 120.5; }                 // callers get a deprecation warning
        double readEnergy() { return readKwh(); }

        @Override
        public String toString() { return "OldMeter"; }    // @Override catches typos like tostring()
    }

    @SuppressWarnings({"rawtypes", "unchecked"})          // we know this legacy code is unsafe
    static List legacy() {
        List l = new ArrayList();
        l.add("mixed");
        l.add(42);
        return l;
    }

    public static void main(String[] args) throws NoSuchMethodException {
        Converter cToF = c -> c * 9 / 5 + 32;
        System.out.println("37 C = " + cToF.convert(37) + " F");
        System.out.println("energy " + new OldMeter().readEnergy() + ", legacy list " + legacy());
        Deprecated d = OldMeter.class.getDeclaredMethod("readKwh").getAnnotation(Deprecated.class);
        System.out.println("readKwh deprecated since " + d.since() + ", for removal " + d.forRemoval());
    }
}
```

### Example 2: A custom annotation for validation, read with reflection  ([`Example2.java`](Example2.java))

```java
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Range {
    double min();
    double max();
    String unit() default "";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotBlank { }

class InverterConfig {
    @NotBlank String name = "INV-01";
    @Range(min = 180, max = 260, unit = "V") double outputVoltage = 275;
    @Range(min = 49.5, max = 50.5, unit = "Hz") double frequency = 50.02;
    @Range(min = 0, max = 100, unit = "%") int maxLoad = 85;
    @NotBlank String site = " ";
}

public class Example2 {
    static List<String> validate(Object obj) throws IllegalAccessException {
        List<String> errors = new ArrayList<>();
        for (Field f : obj.getClass().getDeclaredFields()) {
            f.setAccessible(true);
            Object value = f.get(obj);
            Range r = f.getAnnotation(Range.class);
            if (r != null) {
                double v = ((Number) value).doubleValue();
                if (v < r.min() || v > r.max()) errors.add(f.getName() + " = " + v + r.unit() + " not in [" + r.min() + ", " + r.max() + "]");
            }
            if (f.isAnnotationPresent(NotBlank.class) && value.toString().isBlank()) errors.add(f.getName() + " must not be blank");
        }
        return errors;
    }

    public static void main(String[] args) throws IllegalAccessException {
        List<String> errors = validate(new InverterConfig());
        System.out.println(errors.isEmpty() ? "config valid" : errors.size() + " problems:");
        errors.forEach(e -> System.out.println("  - " + e));
    }
}
```

### Example 3: Annotation-driven command dispatcher  ([`Example3.java`](Example3.java))

```java
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.TreeMap;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Command {
    String value();                      // the name: @Command("status")
    String help() default "";
}

class ControllerCommands {
    @Command(value = "status", help = "show the controller status")
    String status() { return "running, battery 76%"; }

    @Command(value = "island", help = "disconnect from the grid")
    String island() { return "switched to island mode"; }

    @Command("reset")
    String reset() { return "counters cleared"; }

    String helperNotACommand() { return "hidden"; }
}

public class Example3 {
    public static void main(String[] args) throws Exception {
        ControllerCommands target = new ControllerCommands();
        Map<String, Method> commands = new TreeMap<>();
        for (Method m : ControllerCommands.class.getDeclaredMethods()) {
            Command c = m.getAnnotation(Command.class);
            if (c != null) commands.put(c.value(), m);
        }
        System.out.println("available commands:");
        commands.forEach((name, m) -> System.out.println("  " + name + "  " + m.getAnnotation(Command.class).help()));
        for (String input : new String[] {"status", "island", "reboot"}) {
            Method m = commands.get(input);
            System.out.println("> " + input + " : " + (m == null ? "unknown command" : m.invoke(target)));
        }
    }
}
```

## Practice

1. Create `@Author(name, date)` and print the annotation of every method in a class.
2. Write `@Min(value)` for int fields and validate an object.
3. What happens if you forget `@Retention(RUNTIME)` and try to read the annotation?
4. List five annotations from frameworks you have heard of and what they do.

---

[⬅ Day 101](../Day-101-Virtual-Threads-and-Structured-Thinking-about-Concurrency-Java-21/README.md) · [🏠 Home](../README.md) · [Day 103 ➡](../Day-103-Reflection-Inspecting-and-Using-Classes-at-Run-Time/README.md)
