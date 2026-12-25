# Day 001 · What is Java and Why Learn It

_Introduction_

## Java in one paragraph
**Java** is a general-purpose, **object-oriented**, **compiled-to-bytecode** programming language released by Sun Microsystems in **1995** (now developed by Oracle and the OpenJDK community). Its promise is **"Write Once, Run Anywhere" (WORA)**: Java source code is compiled into **bytecode** that runs on any device with a **Java Virtual Machine (JVM)** — Windows, Linux, macOS, servers, Android phones, smart cards.

## Where Java is used
- **Enterprise back ends**: banking, insurance, e-commerce, railway and airline booking systems (Spring Boot)
- **Android apps** (Java and Kotlin, both run on Java-style virtual machines)
- **Big data**: Hadoop, Spark (Scala/Java), Kafka, Elasticsearch
- **Web servers and microservices**, cloud platforms
- **Desktop tools**: IntelliJ IDEA, Eclipse, NetBeans are written in Java
- **Embedded and IoT**, smart cards (Java Card), Blu-ray players
- **Scientific and engineering software**, trading systems, games (Minecraft Java Edition)

## Main features
| Feature | Meaning |
|---------|---------|
| Simple | C-like syntax without pointers, manual memory management or multiple class inheritance |
| Object-oriented | everything is organised in classes and objects |
| Platform independent | bytecode runs on any JVM |
| Secure | no pointer arithmetic, bytecode verifier, sandboxing |
| Robust | strong typing, exceptions, automatic **garbage collection** |
| Multithreaded | built-in support for threads and concurrency |
| High performance | the **JIT compiler** turns hot code into native machine code |
| Huge ecosystem | thousands of libraries, Maven Central, Spring, Hibernate, JUnit |

## Versions you should know
| Version | Year | Highlights |
|---------|------|-----------|
| Java 1.0 | 1996 | first release |
| Java 5 | 2004 | generics, enhanced for, autoboxing, enums, annotations, varargs |
| **Java 8 (LTS)** | 2014 | **lambdas, streams**, `Optional`, new date/time API |
| Java 9 | 2017 | modules (JPMS), JShell |
| Java 10 | 2018 | `var` for local variables |
| **Java 11 (LTS)** | 2018 | run a single file with `java File.java`, `HttpClient` |
| Java 14–16 | 2020–21 | switch expressions, **records**, text blocks, pattern matching for `instanceof` |
| **Java 17 (LTS)** | 2021 | **sealed classes** |
| **Java 21 (LTS)** | 2023 | **virtual threads**, pattern matching for `switch`, record patterns, sequenced collections |

**LTS** = Long-Term Support: companies use these. This course uses **Java 21** and points out which version introduced each feature.

## Java editions
- **Java SE** (Standard Edition): the core language and libraries — this course
- **Jakarta EE** (formerly Java EE): enterprise APIs (servlets, JPA)
- **Java ME**: small devices

## How to use this course
Read the notes, **type** the examples yourself, run them, change them, then solve the practice questions. Every example file starts with the command to run it.

## Examples

### Example 1: Hello, Java!  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
        System.out.println("Write once, run anywhere.");
    }
}
```

### Example 2: Java tells you about the machine it runs on  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        System.out.println("Java version  : " + System.getProperty("java.version"));
        System.out.println("Java vendor   : " + System.getProperty("java.vendor"));
        System.out.println("OS name       : " + System.getProperty("os.name"));
        System.out.println("CPU cores     : " + Runtime.getRuntime().availableProcessors());
        System.out.println("Max memory    : " + Runtime.getRuntime().maxMemory() / (1024 * 1024) + " MB");
    }
}
```

### Example 3: A first look at objects: a tiny class  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    // A class is a blueprint; objects are made from it
    static class Student {
        String name;
        double cgpa;

        Student(String name, double cgpa) {
            this.name = name;
            this.cgpa = cgpa;
        }

        String describe() {
            return name + " has CGPA " + cgpa;
        }
    }

    public static void main(String[] args) {
        Student a = new Student("Prasanna", 8.7);
        Student b = new Student("Kavya", 9.1);
        System.out.println(a.describe());
        System.out.println(b.describe());
    }
}
```

## Practice

1. Change example 1 to print your name, college and branch on three lines.
2. Run example 2 on two different computers (or an online compiler). What changes and what stays the same?
3. List five applications you use that are probably written (at least partly) in Java.
4. In example 3, create a third student and print it.

---

[🏠 Home](../README.md) · [Day 002 ➡](../Day-002-JDK-JRE-and-JVM-Installing-Java-and-an-IDE/README.md)
