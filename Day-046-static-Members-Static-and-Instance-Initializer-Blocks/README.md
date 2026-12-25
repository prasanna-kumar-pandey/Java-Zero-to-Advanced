# Day 046 · static Members, Static and Instance Initializer Blocks

_Object-Oriented Programming_

## static = belongs to the class, not to an object
```java
class Student {
    static int count = 0;            // one copy shared by all objects
    static final String COLLEGE = "NIT Kurukshetra";   // constant
    final int roll;

    Student() { roll = ++count; }

    static int getCount() { return count; }   // static method
}
```
- Access with the class name: `Student.count`, `Student.getCount()`.
- A **static method** has no `this`: it cannot use instance fields or instance methods directly.
- Utility classes (`Math`, `Arrays`, `Collections`) contain only static methods.

## Initializer blocks
```java
static { ... }     // runs once, when the class is first loaded (complex static setup)
{ ... }            // instance initializer: runs before the constructor body, for every object
```

## Order of initialization
1. static fields and static blocks (top to bottom), once per class
2. for every `new`: instance fields and instance blocks (top to bottom), then the constructor body
3. With inheritance: parent static → child static → parent instance + constructor → child instance + constructor

## Examples

### Example 1: Counting objects with a static field  ([`Example1.java`](Example1.java))

```java
class Ticket {
    private static int nextNumber = 1001;
    private static int issued = 0;
    static final String COUNTER = "Ambala Cantt";

    final int number;
    final String passenger;

    Ticket(String passenger) {
        this.passenger = passenger;
        this.number = nextNumber++;
        issued++;
    }

    static int issued() { return issued; }

    @Override
    public String toString() { return "Ticket " + number + " for " + passenger + " at " + COUNTER; }
}

public class Example1 {
    public static void main(String[] args) {
        System.out.println("issued so far: " + Ticket.issued());
        Ticket a = new Ticket("Ritu");
        Ticket b = new Ticket("Sameer");
        Ticket c = new Ticket("Tanya");
        System.out.println(a + "\n" + b + "\n" + c);
        System.out.println("issued so far: " + Ticket.issued());
    }
}
```

### Example 2: The order of static blocks, instance blocks and constructors  ([`Example2.java`](Example2.java))

```java
class Parent {
    static { System.out.println("1. Parent static block"); }
    { System.out.println("3. Parent instance block"); }
    Parent() { System.out.println("4. Parent constructor"); }
}

class Child extends Parent {
    static { System.out.println("2. Child static block"); }
    private final String tag = log("5. Child field initializer");
    { System.out.println("6. Child instance block"); }
    Child() { System.out.println("7. Child constructor (tag=" + tag + ")"); }

    static String log(String msg) { System.out.println(msg); return "ok"; }
}

public class Example2 {
    public static void main(String[] args) {
        System.out.println("--- first object ---");
        new Child();
        System.out.println("--- second object (static blocks do not run again) ---");
        new Child();
    }
}
```

### Example 3: A utility class with only static methods and a static lookup table  ([`Example3.java`](Example3.java))

```java
import java.util.HashMap;
import java.util.Map;

final class ElectricalUtils {
    private ElectricalUtils() { }                       // no objects of a utility class

    static final Map<String, Double> RESISTIVITY;       // ohm-metre at 20 C
    static {
        RESISTIVITY = new HashMap<>();
        RESISTIVITY.put("copper", 1.68e-8);
        RESISTIVITY.put("aluminium", 2.65e-8);
        RESISTIVITY.put("silver", 1.59e-8);
    }

    static double resistance(String material, double lengthM, double areaMm2) {
        return RESISTIVITY.get(material) * lengthM / (areaMm2 * 1e-6);
    }

    static double voltageDrop(double currentA, double resistanceOhm) { return currentA * resistanceOhm; }
}

public class Example3 {
    public static void main(String[] args) {
        for (String m : new String[] {"copper", "aluminium"}) {
            double r = ElectricalUtils.resistance(m, 2 * 50, 4);           // 50 m run, go and return
            System.out.printf("%-9s 4 mm2, 50 m: R = %.4f ohm, drop at 20 A = %.2f V%n", m, r, ElectricalUtils.voltageDrop(20, r));
        }
    }
}
```

## Practice

1. Give every `Employee` an auto-generated id like EMP001 using a static counter.
2. Can a static method call an instance method directly? Try it and read the error.
3. Load a table of tax slabs in a static block.
4. Predict the output order when a class has two static blocks and two instance blocks.

---

[⬅ Day 045](../Day-045-Constructors-this-and-Constructor-Chaining/README.md) · [🏠 Home](../README.md) · [Day 047 ➡](../Day-047-Encapsulation-and-Access-Modifiers/README.md)
