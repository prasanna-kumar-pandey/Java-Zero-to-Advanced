# Day 103 · Reflection: Inspecting and Using Classes at Run Time

_Advanced Java_

## The Class object
Every type has a `Class` object: `String.class`, `obj.getClass()`, `Class.forName("java.util.ArrayList")`.

## What you can do
| Task | API |
|------|-----|
| names, modifiers, superclass, interfaces | `getName`, `getSimpleName`, `getModifiers`, `getSuperclass`, `getInterfaces` |
| fields | `getFields()` (public, inherited), `getDeclaredFields()` (all, this class), `field.get/set`, `setAccessible(true)` |
| methods | `getMethods`, `getDeclaredMethods`, `method.invoke(obj, args)` |
| constructors | `getDeclaredConstructor(types).newInstance(args)` |
| records/enums/sealed | `getRecordComponents`, `getEnumConstants`, `getPermittedSubclasses` |
| generics, annotations | `getGenericType`, `getAnnotation` |
| dynamic proxies | `Proxy.newProxyInstance` |

## Uses and costs
Frameworks (Spring, Hibernate, JUnit, Jackson), serializers, plugin loading, debuggers and IDEs. Costs: slower, no compile-time checks, breaks encapsulation; the module system can block access to JDK internals.

## Examples

### Example 1: Inspecting a class: fields, methods and constructors  ([`Example1.java`](Example1.java))

```java
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

class Transformer implements Comparable<Transformer> {
    public static final String STANDARD = "IS 1180";
    private final String id;
    protected double ratingKva;
    private double loadKva;

    public Transformer(String id, double ratingKva) { this.id = id; this.ratingKva = ratingKva; }
    private Transformer() { this("unnamed", 100); }

    public double loadPercent() { return 100 * loadKva / ratingKva; }
    public void addLoad(double kva) { loadKva += kva; }
    private void secretCalibration() { loadKva *= 0.98; }
    public int compareTo(Transformer o) { return Double.compare(ratingKva, o.ratingKva); }
}

public class Example1 {
    public static void main(String[] args) {
        Class<?> c = Transformer.class;
        System.out.println("class " + c.getSimpleName() + " extends " + c.getSuperclass().getSimpleName()
                + " implements " + Arrays.stream(c.getInterfaces()).map(Class::getSimpleName).toList());
        System.out.println("fields:");
        for (Field f : c.getDeclaredFields()) System.out.println("  " + Modifier.toString(f.getModifiers()) + " " + f.getType().getSimpleName() + " " + f.getName());
        System.out.println("methods:");
        Arrays.stream(c.getDeclaredMethods()).filter(m -> !m.isBridge()).map(m -> "  " + Modifier.toString(m.getModifiers()) + " " + m.getReturnType().getSimpleName() + " " + m.getName() + "(" + m.getParameterCount() + " params)")
              .sorted().distinct().forEach(System.out::println);
        System.out.println("constructors:");
        for (Constructor<?> k : c.getDeclaredConstructors()) System.out.println("  " + Modifier.toString(k.getModifiers()) + " " + Arrays.stream(k.getParameterTypes()).map(Class::getSimpleName).toList());
        Method[] publicMethods = c.getMethods();
        System.out.println("public methods including inherited from Object: " + publicMethods.length + " (the compiler also adds a hidden bridge method for compareTo(Object))");
    }
}
```

### Example 2: Creating objects, calling methods and changing private fields  ([`Example2.java`](Example2.java))

```java
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

class Motor {
    private final String model;
    private int speedRpm;
    Motor(String model) { this.model = model; }
    private void start(int rpm) { speedRpm = rpm; }
    public String status() { return model + " at " + speedRpm + " rpm"; }
}

public class Example2 {
    public static void main(String[] args) throws Exception {
        Class<?> c = Class.forName("Motor");                                  // load by name
        Constructor<?> ctor = c.getDeclaredConstructor(String.class);
        Object m = ctor.newInstance("IE3-7.5kW");

        Method start = c.getDeclaredMethod("start", int.class);
        start.setAccessible(true);                                            // break into a private method
        start.invoke(m, 1450);
        System.out.println(c.getMethod("status").invoke(m));

        Field speed = c.getDeclaredField("speedRpm");
        speed.setAccessible(true);
        speed.setInt(m, 2900);
        System.out.println("after changing a private field: " + ((Motor) m).status());

        try {
            c.getMethod("start", int.class);                                  // getMethod only finds public methods
        } catch (NoSuchMethodException e) {
            System.out.println("getMethod cannot see private start(): " + e.getMessage());
        }
    }
}
```

### Example 3: A dynamic proxy that logs and times every call  ([`Example3.java`](Example3.java))

```java
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.Arrays;

interface BillingService {
    double bill(String consumer, double units);
    String status();
}

class RealBilling implements BillingService {
    public double bill(String consumer, double units) { return units <= 100 ? units * 3 : 300 + (units - 100) * 6.5; }
    public String status() { return "billing OK"; }
}

public class Example3 {
    @SuppressWarnings("unchecked")
    static <T> T logged(T target, Class<T> iface) {
        InvocationHandler h = (proxy, method, args) -> {
            long t0 = System.nanoTime();
            Object result = method.invoke(target, args);
            System.out.printf("  [proxy] %s%s -> %s (%s)%n", method.getName(), args == null ? "()" : Arrays.toString(args), result,
                    System.nanoTime() - t0 >= 0 ? "timed" : "?");
            return result;
        };
        return (T) Proxy.newProxyInstance(iface.getClassLoader(), new Class<?>[] {iface}, h);
    }

    public static void main(String[] args) {
        BillingService service = logged(new RealBilling(), BillingService.class);
        double a = service.bill("C-101", 85);
        double b = service.bill("C-102", 240);
        System.out.println("total billed " + (a + b) + ", " + service.status());
        System.out.println("proxy class is generated at run time: " + service.getClass().getSimpleName().startsWith("$Proxy"));
    }
}
```

## Practice

1. Print all public methods of `java.lang.String` that start with "to".
2. Write a generic `toString(Object o)` that prints all fields and values using reflection.
3. Load a class by name from a string read from the user and create an object.
4. Why is reflection slower and less safe than normal calls?

---

[⬅ Day 102](../Day-102-Annotations-Built-in-and-Custom/README.md) · [🏠 Home](../README.md) · [Day 104 ➡](../Day-104-JVM-Internals-Class-Loading-Memory-Areas-and-Garbage-Collection/README.md)
