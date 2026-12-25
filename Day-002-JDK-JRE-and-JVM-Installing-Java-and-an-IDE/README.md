# Day 002 · JDK, JRE and JVM: Installing Java and an IDE

_Introduction_

## Three terms everyone asks about
| Term | What it is | Contains |
|------|------------|----------|
| **JVM** (Java Virtual Machine) | the engine that runs bytecode | class loader, bytecode verifier, interpreter, **JIT compiler**, garbage collector |
| **JRE** (Java Runtime Environment) | what you need to **run** Java programs | JVM + core libraries |
| **JDK** (Java Development Kit) | what you need to **develop** | JRE + `javac` compiler, `jshell`, `javadoc`, `jar`, `javap`, `jdb`, … |

```
JDK  =  JRE  +  development tools
JRE  =  JVM  +  class libraries
```
The JVM is platform **dependent** (there is one for each OS); bytecode is platform **independent**. Since Java 11 the JRE is no longer shipped separately — install the JDK.

## Installing the JDK
**Windows / macOS / Linux**: download **Eclipse Temurin 21** from adoptium.net (or Oracle JDK 21) and run the installer. On Windows tick "Set JAVA_HOME" and "Add to PATH".

Linux (Ubuntu): `sudo apt install openjdk-21-jdk`
macOS (Homebrew): `brew install openjdk@21`

Check in a new terminal:
```
java -version
javac -version
```

## JAVA_HOME and PATH
- `JAVA_HOME` points to the JDK folder (used by Maven, Gradle and IDEs).
- `PATH` must contain `JAVA_HOME/bin` so that `java` and `javac` work in any folder.

## IDEs
| IDE | Notes |
|-----|-------|
| **IntelliJ IDEA Community** | best Java support, free; New Project → Java → JDK 21 |
| **VS Code** + "Extension Pack for Java" | light, good for small programs |
| Eclipse, NetBeans | classic free IDEs |
| Online | onlinegdb.com, replit.com, jdoodle.com |

## JShell: try code without a class
Type `jshell` in a terminal: `jshell> 2 + 3 * 4` → `14`. Great for experiments. `/exit` to quit.

## Examples

### Example 1: Check that your installation works  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        System.out.println("JDK works!");
        System.out.println("java.home      = " + System.getProperty("java.home"));
        System.out.println("Runtime version= " + Runtime.version());
        System.out.println("Feature release= " + Runtime.version().feature());
        System.out.println("user.dir       = (the folder you ran the program from)");
    }
}
```

### Example 2: Reading environment variables like JAVA_HOME and PATH  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        String javaHome = System.getenv("JAVA_HOME");
        System.out.println("JAVA_HOME is " + (javaHome == null ? "not set (fine if java works)" : "set"));

        String path = System.getenv("PATH");
        if (path != null) {
            String[] parts = path.split(java.io.File.pathSeparator);
            System.out.println("PATH has " + parts.length + " folders; the separator on this OS is '"
                    + java.io.File.pathSeparator + "'");
        }
        System.out.println("File separator on this OS: '" + java.io.File.separator + "'");
    }
}
```

### Example 3: Things you would normally try in JShell  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        // Each line below could be typed directly into jshell without the class around it
        System.out.println(2 + 3 * 4);
        System.out.println(Math.sqrt(2));
        System.out.println("NIT".repeat(3));
        System.out.println(Integer.MAX_VALUE);
        System.out.println(java.time.LocalDate.of(2025, 11, 26).getDayOfWeek());
    }
}
```

## Practice

1. Install JDK 21 and IntelliJ IDEA, create a project and run example 1.
2. Open `jshell` and calculate 17 % 5, 2 to the power 10 (`Math.pow`), and `"java".toUpperCase()`.
3. Explain the difference between JDK, JRE and JVM in your own words.
4. Which tool in the JDK turns `.java` files into `.class` files?

---

[⬅ Day 001](../Day-001-What-is-Java-and-Why-Learn-It/README.md) · [🏠 Home](../README.md) · [Day 003 ➡](../Day-003-Your-First-Program-Structure-of-a-Java-Program/README.md)
