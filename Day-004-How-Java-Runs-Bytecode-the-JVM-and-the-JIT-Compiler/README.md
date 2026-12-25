# Day 004 · How Java Runs: Bytecode, the JVM and the JIT Compiler

_Introduction_

## From source code to a running program
```
Hello.java --javac--> Hello.class (bytecode) --java--> JVM: class loader -> verifier -> interpreter + JIT -> CPU
```
| Step | Tool | What happens |
|------|------|--------------|
| **Compile** | `javac Hello.java` | checks syntax and types, produces **bytecode** in `Hello.class` (one `.class` per class) |
| **Load** | class loader | loads `.class` files when they are first needed (bootstrap, platform, application loaders) |
| **Verify** | bytecode verifier | makes sure the bytecode is safe (no illegal memory access, stack correct) |
| **Execute** | interpreter | runs bytecode instruction by instruction |
| **Optimise** | **JIT compiler** (C1, C2) | compiles frequently used ("hot") methods to **native machine code** while the program runs |
| **Clean up** | garbage collector | frees objects that are no longer reachable |

## Ways to run
```
javac Hello.java      # compile -> Hello.class
java Hello            # run the class (no .class extension!)
java Hello.java       # Java 11+: compile in memory and run a single-file program
javap -c Hello        # show the bytecode instructions
jar cfe app.jar Hello *.class ; java -jar app.jar     # package into a JAR
```

## Compile-time vs run-time errors
| Error | When | Example |
|-------|------|---------|
| Compile-time | `javac` | missing `;`, wrong type, undefined variable |
| Run-time (exception) | while running | `ArithmeticException: / by zero`, `NullPointerException`, `ArrayIndexOutOfBoundsException` |
| Logical | output is wrong | `<` instead of `<=` |

## Why is Java both compiled and interpreted?
It is **compiled** to bytecode (by javac) and the bytecode is **interpreted and JIT-compiled** by the JVM. That is how it is portable and still fast.

## Classpath
The JVM finds classes using the **classpath** (`-cp` / `-classpath`): folders and JAR files. Default: the current folder.

## Examples

### Example 1: Watching the JIT compiler speed up a loop  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static long sumOfSquares(int n) {
        long s = 0;
        for (int i = 1; i <= n; i++) s += (long) i * i;
        return s;
    }

    public static void main(String[] args) {
        // The same work done several times: later rounds are usually faster
        // because the JIT has compiled sumOfSquares to machine code.
        for (int round = 1; round <= 5; round++) {
            long start = System.nanoTime();
            long r = sumOfSquares(5_000_000);
            long micros = (System.nanoTime() - start) / 1000;
            System.out.println("round " + round + ": result " + r + " in " + micros + " microseconds");
        }
    }
}
```

### Example 2: A run-time error (exception) and its stack trace  ([`Example2.java`](Example2.java))

```java
// Exit: 1
public class Example2 {
    static int average(int total, int count) {
        return total / count;              // throws ArithmeticException when count is 0
    }

    public static void main(String[] args) {
        System.out.println("average(90, 3) = " + average(90, 3));
        System.out.println("now dividing by zero...");
        System.out.println(average(90, 0)); // the program stops here with a stack trace (exit code 1)
    }
}
```

### Example 3: Which class loader loaded a class?  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        System.out.println("Example3 loaded by   : " + Example3.class.getClassLoader().getName());
        System.out.println("String loaded by : " + String.class.getClassLoader() + " (null = bootstrap loader)");
        System.out.println("java.sql.Date by : " + java.sql.Date.class.getClassLoader().getName());
        System.out.println("Class file version for this JVM: " + System.getProperty("java.class.version"));
    }
}
```

## Practice

1. Compile example 1 with `javac`, then run `javap -c Example1` and find the loop instructions.
2. Make a JAR file of example 1 and run it with `java -jar`.
3. Write one compile-time error, one run-time error and one logical error.
4. Why does Java need a JVM for every operating system, but only one `.class` file?

---

[⬅ Day 003](../Day-003-Your-First-Program-Structure-of-a-Java-Program/README.md) · [🏠 Home](../README.md) · [Day 005 ➡](../Day-005-Building-Blocks-Tokens-Keywords-Identifiers-Comments-and-Naming-Conventions/README.md)
