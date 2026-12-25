# Day 006 · Variables: Declaration, Initialization, Scope and var

_Basics_

## What is a variable?
A named storage location with a **type**. Java is **statically typed**: the type is fixed at compile time.
```java
int marks;               // declaration
marks = 85;              // assignment
int age = 20;            // declaration + initialization
int a = 1, b = 2;        // several at once
var city = "Kurukshetra";   // Java 10+: type inferred (String)
```

## Kinds of variables
| Kind | Declared | Default value | Lifetime |
|------|----------|---------------|----------|
| **Local** | inside a method or block | **none**: must be assigned before use (compile error otherwise) | while the block runs |
| **Instance** (field) | in a class, without `static` | 0 / false / null | as long as the object |
| **Static** (class variable) | in a class, with `static` | 0 / false / null | whole program |
| Parameter | in a method's parentheses | the argument | during the call |

## Scope
A variable is visible from its declaration to the end of the block `{ }` where it is declared. Java does **not** allow a local variable to shadow another local variable in an enclosing block (unlike C).

## var (local variable type inference)
- Only for **local variables with an initializer**: `var list = new ArrayList<String>();`
- Not for fields, parameters or return types; not `var x;` or `var x = null;`.
- The type is still fixed at compile time; `var` just saves typing. Use it when the type is obvious from the right side.

## Examples

### Example 1: Local, instance and static variables  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static int objectsCreated = 0;      // static: one copy shared by all objects
    String name;                        // instance: one copy per object
    int units;                          // instance fields get default value 0

    Example1(String name) {
        this.name = name;
        objectsCreated++;
    }

    public static void main(String[] args) {
        int localCount = 3;             // local: must be initialized before use
        Example1 m1 = new Example1("Meter-A");
        Example1 m2 = new Example1("Meter-B");
        m1.units = 120;

        System.out.println(m1.name + " units = " + m1.units);
        System.out.println(m2.name + " units = " + m2.units + " (default value)");
        System.out.println("objects created = " + objectsCreated);
        System.out.println("local count = " + localCount);
        // int y; System.out.println(y);   compile error: variable y might not have been initialized
    }
}
```

### Example 2: Scope of variables in blocks and loops  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        int total = 0;
        for (int i = 1; i <= 5; i++) {        // i exists only inside the loop
            int square = i * i;               // square exists only in one iteration
            total += square;
        }
        // System.out.println(i);             compile error: cannot find symbol i
        System.out.println("sum of squares 1..5 = " + total);

        {
            int temp = 42;                    // a block of its own
            System.out.println("temp inside block = " + temp);
        }
        // int total = 5;                     compile error: total is already defined (no shadowing of locals)
    }
}
```

### Example 3: Using var for local variables  ([`Example3.java`](Example3.java))

```java
import java.util.ArrayList;
import java.util.HashMap;

public class Example3 {
    public static void main(String[] args) {
        var count = 10;                          // int
        var price = 99.5;                        // double
        var college = "NIT Kurukshetra";         // String
        var marks = new ArrayList<Integer>();    // ArrayList<Integer>
        marks.add(91);
        marks.add(78);
        var cityPins = new HashMap<String, Integer>();
        cityPins.put("Kurukshetra", 136119);

        System.out.println(count + " " + price + " " + college + " " + marks + " " + cityPins);
        System.out.println("college is a " + ((Object) college).getClass().getSimpleName());
        // count = "ten";   compile error: var does not make Java dynamically typed
    }
}
```

## Practice

1. Declare variables for roll number, name, CGPA and hostel; print them.
2. What happens if you print a local variable that was never assigned? Try it.
3. Make a class with a static counter and an instance field; create three objects and print both.
4. Rewrite example 3 without `var`. Which version is easier to read?

---

[⬅ Day 005](../Day-005-Building-Blocks-Tokens-Keywords-Identifiers-Comments-and-Naming-Conventions/README.md) · [🏠 Home](../README.md) · [Day 007 ➡](../Day-007-Primitive-Data-Types/README.md)
