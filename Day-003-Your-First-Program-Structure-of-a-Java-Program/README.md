# Day 003 · Your First Program: Structure of a Java Program

_Introduction_

## Hello World, line by line
```java
public class Hello {                          // 1. a class; the file must be named Hello.java
    public static void main(String[] args) {  // 2. the entry point
        System.out.println("Hello");          // 3. a statement
    }                                         // 4. end of main
}                                             // 5. end of class
```
| Part | Meaning |
|------|---------|
| `public` | visible to everyone (the JVM must reach `main`) |
| `class Hello` | every piece of code lives inside a class |
| `static` | `main` belongs to the class, so no object is needed to call it |
| `void` | `main` returns nothing |
| `String[] args` | command-line arguments |
| `System.out.println` | `System` class → `out` object (a `PrintStream`) → `println` method |

## Rules
- A file can contain **at most one public top-level class**, and the file name must match it exactly (case-sensitive): `Hello.java`.
- Java is **case-sensitive**: `System` ≠ `system`.
- Statements end with `;`, blocks use `{ }`.
- Since Java 21 (preview) and Java 25, simpler forms like `void main()` exist, but the classic form above works everywhere.

## Typical structure of a source file
```java
package com.nitk.course;     // 1. optional package (first line)
import java.util.Scanner;    // 2. imports
public class App {           // 3. one public class (+ other non-public classes)
    // fields, constructors, methods, main
}
```

## print vs println vs printf
`print` stays on the same line, `println` adds a newline, `printf` formats (`%d`, `%.2f`, `%s`).

## Escape sequences
`\n` new line, `\t` tab, `\"` quote, `\\` backslash, `\'` single quote, `A` a Unicode character.

## Examples

### Example 1: A program with all the usual parts  ([`Example1.java`](Example1.java))

```java
/*
 * Program : Welcome message
 * Author  : Prasanna Kumar Pandey
 */
import java.time.LocalDate;            // an import

public class Example1 {
    static final String COLLEGE = "NIT Kurukshetra";     // a constant (field)

    static void greet(String name) {                     // a method
        System.out.println("Welcome, " + name + ", to Java at " + COLLEGE + "!");
    }

    public static void main(String[] args) {             // the entry point
        greet("Prasanna");
        System.out.println("Today is " + LocalDate.of(2025, 11, 26));
    }
}
```

### Example 2: print, println, printf and escape sequences  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        System.out.print("No newline after this. ");
        System.out.println("println adds one.");
        System.out.printf("%s scored %d marks (%.1f%%)%n", "Asha", 437, 87.4);

        System.out.println("Name\tBranch\tYear");
        System.out.println("Ravi\tEE\t2");
        System.out.println("He said \"Java\" and used a backslash \\");
        System.out.println("Unicode: अ आ ₹ Ω");   // Hindi letters, rupee sign, Omega
    }
}
```

### Example 3: Several classes in one file  ([`Example3.java`](Example3.java))

```java
// Only ONE class may be public, and it gives the file its name.
class Greeter {
    String greet(String who) {
        return "Namaste, " + who + "!";
    }
}

class Farewell {
    String bye(String who) {
        return "Phir milenge, " + who + ".";
    }
}

public class Example3 {
    public static void main(String[] args) {
        Greeter g = new Greeter();
        Farewell f = new Farewell();
        System.out.println(g.greet("Java learner"));
        System.out.println(f.bye("Java learner"));
    }
}
```

## Practice

1. Print your biodata in a neat table using `\t` and `printf`.
2. Rename the class in example 1 without renaming the file and compile with `javac`. Read the error.
3. Remove `static` from `main` and run it. What does the JVM say?
4. Print the rupee symbol and your name in Devanagari using Unicode escapes.

---

[⬅ Day 002](../Day-002-JDK-JRE-and-JVM-Installing-Java-and-an-IDE/README.md) · [🏠 Home](../README.md) · [Day 004 ➡](../Day-004-How-Java-Runs-Bytecode-the-JVM-and-the-JIT-Compiler/README.md)
