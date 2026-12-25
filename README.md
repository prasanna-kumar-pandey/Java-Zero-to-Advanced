![Java course cover: a stack of 118 cubes](images/cover.png)

# ☕ Java: Zero to Advanced (Day-wise)

**118 days · 354 source files**

A complete, day-by-day Java course from A to Z: the JVM and your first program, the language basics, methods, arrays and strings, **object-oriented programming in depth** (classes, inheritance, polymorphism, abstraction, interfaces, enums, records, sealed classes), exceptions, generics, the **Collections Framework**, lambdas and **Streams**, the date/time API, file I/O and NIO, **multithreading and concurrency** (executors, locks, CompletableFuture, virtual threads), annotations and reflection, JVM internals and garbage collection, networking, JDBC, design patterns, testing, build tools, modern Java (Java 8 → 21) and interview preparation.

Every topic has notes, 2 to 3 worked examples and practice questions.

## 🛠️ Setup (Day 2 explains every step)
1. Install a **JDK 21** (Eclipse Temurin / Oracle JDK / OpenJDK). Check with `java -version` and `javac -version`.
2. Install an editor: **IntelliJ IDEA Community** (recommended) or **VS Code** with the "Extension Pack for Java".
3. Clone this repo: `git clone https://github.com/prasanna-kumar-pandey/Java-Zero-to-Advanced.git`
4. Start at **[Day 001](Day-001-What-is-Java-and-Why-Learn-It/README.md)**.

## ▶️ Running an example
Every `.java` file starts with the command to run it:
```
java Example1.java              # Java 11+: compile and run in one step
javac Example1.java && java Example1    # the classic two-step way
```
Some files contain lines like these (they are normal comments):
- `// Input: 5 7` — sample keyboard input to type when the program asks for it
- `// Compile: javac Main.java Shape.java` — programs made of several files
- `// Args: data.txt 3` — command-line arguments (`java Main data.txt 3`)

### ✅ Tested code
Every program in this repo was compiled with `javac -Xlint:all` on JDK 21 (zero warnings, except two examples that show a compiler warning on purpose) and run with its sample input. Programs that show an error on purpose say so in a comment. The JDBC example needs a database driver JAR, and the JUnit test, `pom.xml` and `build.gradle.kts` files are meant for Maven or Gradle.

## 🎯 Phases

| Phase | What you learn |
|-------|----------------|
| **Introduction** | What Java is, JDK/JRE/JVM, setup, first program, bytecode and the JIT, tokens and conventions |
| **Basics** | Variables, primitive types, literals, `var`, casting, all operators, `Scanner`, `printf`, `Math` |
| **Control Flow** | `if`, classic and enhanced `switch`, loops, labels, pattern and number programs |
| **Methods** | Parameters, pass-by-value, overloading, varargs, recursion, backtracking |
| **Arrays** | 1D, 2D and jagged arrays, `Arrays` class, searching, sorting, command-line arguments |
| **Strings** | Immutability, string pool, `StringBuilder`, string methods, regex, text blocks, `Character` |
| **Object-Oriented Programming** | Classes, constructors, `static`, encapsulation, packages, inheritance, polymorphism, abstract classes, interfaces, inner classes, `Object` methods, enums, records, sealed classes, immutability, SOLID |
| **Exception Handling** | try/catch/finally, checked vs unchecked, custom exceptions, try-with-resources |
| **Generics and Collections** | Wrappers, generic classes and methods, wildcards, List, Set, Map, Queue, Deque, iterators, Comparable/Comparator, `Collections` |
| **Functional Programming** | Lambdas, functional interfaces, method references, Streams, Collectors, `Optional` |
| **Useful APIs** | `java.time`, `BigInteger`, `BigDecimal`, `Random`, `UUID`, `Objects`, `System`/`Runtime`, `Locale` formatting, `Properties` |
| **File I/O** | `Files` and `Path`, readers and writers, byte streams, binary data, serialization, CSV |
| **Multithreading and Concurrency** | Threads, synchronization, wait/notify, executors, futures, locks, atomics, concurrent collections, `CompletableFuture`, virtual threads |
| **Advanced Java** | Annotations, reflection, JVM memory and GC, modules, networking, HTTP, JDBC, design patterns, unit testing, Maven and Gradle, modern Java features |
| **Interview Preparation** | Output questions, theory questions and coding questions with answers |

## 👤 Author

**Prasanna Kumar Pandey**, PhD Scholar (Electrical Engineering, Artificial Neural Networks), NIT Kurukshetra · GitHub: [@prasanna-kumar-pandey](https://github.com/prasanna-kumar-pandey) · LinkedIn: [prasanna-kumar-pandey](https://www.linkedin.com/in/prasanna-kumar-pandey)

More from me: [Python](https://github.com/prasanna-kumar-pandey/Python-Zero-to-Advanced) · [Machine Learning](https://github.com/prasanna-kumar-pandey/Machine-Learning-Zero-to-Advanced) · [MATLAB](https://github.com/prasanna-kumar-pandey/MATLAB-Zero-to-Advanced) · [SQL](https://github.com/prasanna-kumar-pandey/SQL-Zero-to-Advanced) · [C](https://github.com/prasanna-kumar-pandey/C-Programming-Zero-to-Advanced) · [C++](https://github.com/prasanna-kumar-pandey/CPP-Zero-to-Advanced) · [DSA with Java](https://github.com/prasanna-kumar-pandey/DSA-with-Java) · [AgentML Studio](https://github.com/prasanna-kumar-pandey/AgentML-Studio)

If this course helps you, please ⭐ star the repo and share it!

# 📅 Day-wise Contents

## Introduction (Day 1 – Day 5)

_What Java is and where it is used, the JDK, JRE and JVM, installing the tools, your first program, how Java code becomes bytecode and runs on the JVM, and the building blocks of Java source code._

| Day | Topic | Files |
|-----|-------|-------|
| 001 | [What is Java and Why Learn It](Day-001-What-is-Java-and-Why-Learn-It/README.md) | 3 |
| 002 | [JDK, JRE and JVM: Installing Java and an IDE](Day-002-JDK-JRE-and-JVM-Installing-Java-and-an-IDE/README.md) | 3 |
| 003 | [Your First Program: Structure of a Java Program](Day-003-Your-First-Program-Structure-of-a-Java-Program/README.md) | 3 |
| 004 | [How Java Runs: Bytecode, the JVM and the JIT Compiler](Day-004-How-Java-Runs-Bytecode-the-JVM-and-the-JIT-Compiler/README.md) | 3 |
| 005 | [Building Blocks: Tokens, Keywords, Identifiers, Comments and Naming Conventions](Day-005-Building-Blocks-Tokens-Keywords-Identifiers-Comments-and-Naming-Conventions/README.md) | 3 |

## Basics (Day 6 – Day 17)

_Variables, the eight primitive types, literals and constants, var, type conversion and casting, every operator with precedence, keyboard input with Scanner and BufferedReader, formatted output, and the Math class._

| Day | Topic | Files |
|-----|-------|-------|
| 006 | [Variables: Declaration, Initialization, Scope and var](Day-006-Variables-Declaration-Initialization-Scope-and-var/README.md) | 3 |
| 007 | [Primitive Data Types](Day-007-Primitive-Data-Types/README.md) | 3 |
| 008 | [Literals, Constants and Number Formats](Day-008-Literals-Constants-and-Number-Formats/README.md) | 3 |
| 009 | [Type Conversion and Casting](Day-009-Type-Conversion-and-Casting/README.md) | 3 |
| 010 | [Arithmetic Operators, Integer Division and Overflow](Day-010-Arithmetic-Operators-Integer-Division-and-Overflow/README.md) | 3 |
| 011 | [Relational, Logical and Conditional Operators](Day-011-Relational-Logical-and-Conditional-Operators/README.md) | 3 |
| 012 | [Bitwise and Shift Operators](Day-012-Bitwise-and-Shift-Operators/README.md) | 3 |
| 013 | [Assignment, Increment/Decrement and Operator Precedence](Day-013-Assignment-Increment-Decrement-and-Operator-Precedence/README.md) | 3 |
| 014 | [Keyboard Input: Scanner and BufferedReader](Day-014-Keyboard-Input-Scanner-and-BufferedReader/README.md) | 3 |
| 015 | [Formatted Output: printf, String.format and Formatting Numbers](Day-015-Formatted-Output-printf-String-format-and-Formatting-Numbers/README.md) | 3 |
| 016 | [The Math Class and Number Utilities](Day-016-The-Math-Class-and-Number-Utilities/README.md) | 3 |
| 017 | [Practice Day: Programs with Input, Output and Operators](Day-017-Practice-Day-Programs-with-Input-Output-and-Operators/README.md) | 3 |

## Control Flow (Day 18 – Day 25)

_Decisions with if and switch (classic, arrow-style, switch expressions with yield and pattern matching), the while, do-while, for and for-each loops, nested loops, labelled break and continue, and classic pattern and number programs._

| Day | Topic | Files |
|-----|-------|-------|
| 018 | [Decisions with if, else-if and Nested if](Day-018-Decisions-with-if-else-if-and-Nested-if/README.md) | 3 |
| 019 | [The switch Statement and Switch Expressions](Day-019-The-switch-Statement-and-Switch-Expressions/README.md) | 3 |
| 020 | [Loops: while and do-while](Day-020-Loops-while-and-do-while/README.md) | 3 |
| 021 | [Loops: for and the Enhanced for-each](Day-021-Loops-for-and-the-Enhanced-for-each/README.md) | 3 |
| 022 | [Nested Loops, Labelled break and continue](Day-022-Nested-Loops-Labelled-break-and-continue/README.md) | 3 |
| 023 | [Pattern Programs](Day-023-Pattern-Programs/README.md) | 3 |
| 024 | [Number Programs: Primes, Perfect Numbers, GCD, LCM, Fibonacci and Base Conversion](Day-024-Number-Programs-Primes-Perfect-Numbers-GCD-LCM-Fibonacci-and-Base-Conversion/README.md) | 3 |
| 025 | [Practice Day: Games and Menu Programs with Loops](Day-025-Practice-Day-Games-and-Menu-Programs-with-Loops/README.md) | 3 |

## Methods (Day 26 – Day 30)

_Defining and calling methods, parameters and return values, Java's pass-by-value for primitives and references, overloading, varargs, scope, recursion and backtracking._

| Day | Topic | Files |
|-----|-------|-------|
| 026 | [Methods: Defining, Calling and Returning Values](Day-026-Methods-Defining-Calling-and-Returning-Values/README.md) | 3 |
| 027 | [Parameters: Java is Always Pass-by-Value](Day-027-Parameters-Java-is-Always-Pass-by-Value/README.md) | 3 |
| 028 | [Method Overloading, Varargs and Scope](Day-028-Method-Overloading-Varargs-and-Scope/README.md) | 3 |
| 029 | [Recursion](Day-029-Recursion/README.md) | 3 |
| 030 | [Recursion Problems: Tower of Hanoi, Permutations and Backtracking](Day-030-Recursion-Problems-Tower-of-Hanoi-Permutations-and-Backtracking/README.md) | 3 |

## Arrays (Day 31 – Day 36)

_One-dimensional arrays, the Arrays utility class, two-dimensional and jagged arrays, searching, sorting and classic array problems, and command-line arguments._

| Day | Topic | Files |
|-----|-------|-------|
| 031 | [Arrays: Creating, Accessing and Iterating](Day-031-Arrays-Creating-Accessing-and-Iterating/README.md) | 3 |
| 032 | [The Arrays Utility Class](Day-032-The-Arrays-Utility-Class/README.md) | 3 |
| 033 | [Two-Dimensional and Jagged Arrays](Day-033-Two-Dimensional-and-Jagged-Arrays/README.md) | 3 |
| 034 | [Searching and Sorting Algorithms](Day-034-Searching-and-Sorting-Algorithms/README.md) | 3 |
| 035 | [Classic Array Problems](Day-035-Classic-Array-Problems/README.md) | 3 |
| 036 | [Command-Line Arguments](Day-036-Command-Line-Arguments/README.md) | 3 |

## Strings (Day 37 – Day 43)

_String immutability and the string pool, all the important String methods, StringBuilder and StringBuffer, the Character class, regular expressions, text blocks, formatting and classic string problems._

| Day | Topic | Files |
|-----|-------|-------|
| 037 | [Strings: Creation, Immutability and the String Pool](Day-037-Strings-Creation-Immutability-and-the-String-Pool/README.md) | 3 |
| 038 | [Important String Methods](Day-038-Important-String-Methods/README.md) | 3 |
| 039 | [StringBuilder and StringBuffer](Day-039-StringBuilder-and-StringBuffer/README.md) | 3 |
| 040 | [The Character Class and Unicode](Day-040-The-Character-Class-and-Unicode/README.md) | 3 |
| 041 | [Classic String Problems](Day-041-Classic-String-Problems/README.md) | 3 |
| 042 | [Regular Expressions](Day-042-Regular-Expressions/README.md) | 3 |
| 043 | [Text Blocks, Formatting and Useful String Utilities](Day-043-Text-Blocks-Formatting-and-Useful-String-Utilities/README.md) | 3 |

## Object-Oriented Programming (Day 44 – Day 62)

_Classes and objects, constructors, static members and initialization order, encapsulation and access modifiers, packages, inheritance, overriding and polymorphism, abstract classes, interfaces, final, the Object class, nested and anonymous classes, enums, records, sealed types, immutability, composition, SOLID and cloning._

| Day | Topic | Files |
|-----|-------|-------|
| 044 | [Classes and Objects](Day-044-Classes-and-Objects/README.md) | 3 |
| 045 | [Constructors, this and Constructor Chaining](Day-045-Constructors-this-and-Constructor-Chaining/README.md) | 3 |
| 046 | [static Members, Static and Instance Initializer Blocks](Day-046-static-Members-Static-and-Instance-Initializer-Blocks/README.md) | 3 |
| 047 | [Encapsulation and Access Modifiers](Day-047-Encapsulation-and-Access-Modifiers/README.md) | 3 |
| 048 | [Packages and Imports](Day-048-Packages-and-Imports/README.md) | 3 |
| 049 | [Inheritance and super](Day-049-Inheritance-and-super/README.md) | 3 |
| 050 | [Method Overriding and Polymorphism](Day-050-Method-Overriding-and-Polymorphism/README.md) | 3 |
| 051 | [Abstract Classes](Day-051-Abstract-Classes/README.md) | 3 |
| 052 | [Interfaces: Contracts, default, static and private Methods](Day-052-Interfaces-Contracts-default-static-and-private-Methods/README.md) | 3 |
| 053 | [The final Keyword and Effectively Final](Day-053-The-final-Keyword-and-Effectively-Final/README.md) | 3 |
| 054 | [The Object Class: toString, equals and hashCode](Day-054-The-Object-Class-toString-equals-and-hashCode/README.md) | 3 |
| 055 | [Nested, Inner, Local and Anonymous Classes](Day-055-Nested-Inner-Local-and-Anonymous-Classes/README.md) | 3 |
| 056 | [Enums](Day-056-Enums/README.md) | 3 |
| 057 | [Records (Java 16)](Day-057-Records-Java-16/README.md) | 3 |
| 058 | [Sealed Classes and Interfaces (Java 17)](Day-058-Sealed-Classes-and-Interfaces-Java-17/README.md) | 3 |
| 059 | [Immutability, Composition and Object Relationships](Day-059-Immutability-Composition-and-Object-Relationships/README.md) | 3 |
| 060 | [SOLID Principles](Day-060-SOLID-Principles/README.md) | 3 |
| 061 | [Object Cloning, Copy Constructors and Shallow vs Deep Copy](Day-061-Object-Cloning-Copy-Constructors-and-Shallow-vs-Deep-Copy/README.md) | 3 |
| 062 | [OOP Practice Day: A Library Management Model](Day-062-OOP-Practice-Day-A-Library-Management-Model/README.md) | 3 |

## Exception Handling (Day 63 – Day 66)

_try, catch and finally, the exception hierarchy, checked vs unchecked exceptions, throw and throws, custom exceptions and chaining, try-with-resources, assertions and best practices._

| Day | Topic | Files |
|-----|-------|-------|
| 063 | [Exceptions: try, catch, finally and the Hierarchy](Day-063-Exceptions-try-catch-finally-and-the-Hierarchy/README.md) | 3 |
| 064 | [Checked vs Unchecked Exceptions, throw and throws](Day-064-Checked-vs-Unchecked-Exceptions-throw-and-throws/README.md) | 3 |
| 065 | [Custom Exceptions and Exception Chaining](Day-065-Custom-Exceptions-and-Exception-Chaining/README.md) | 3 |
| 066 | [try-with-resources, Assertions and Best Practices](Day-066-try-with-resources-Assertions-and-Best-Practices/README.md) | 3 |

## Generics and Collections (Day 67 – Day 77)

_Wrapper classes and autoboxing, generic classes and methods, bounded types and wildcards, the Collections Framework (List, Set, Map, Queue, Deque, PriorityQueue), iterators, Comparable and Comparator, the Collections utility class, immutable collections and the equals/hashCode contract in practice._

| Day | Topic | Files |
|-----|-------|-------|
| 067 | [Wrapper Classes, Autoboxing and Unboxing](Day-067-Wrapper-Classes-Autoboxing-and-Unboxing/README.md) | 3 |
| 068 | [Generics: Generic Classes and Methods](Day-068-Generics-Generic-Classes-and-Methods/README.md) | 3 |
| 069 | [Bounded Types and Wildcards](Day-069-Bounded-Types-and-Wildcards/README.md) | 3 |
| 070 | [The Collections Framework and List (ArrayList, LinkedList)](Day-070-The-Collections-Framework-and-List-ArrayList-LinkedList/README.md) | 3 |
| 071 | [Set: HashSet, LinkedHashSet and TreeSet](Day-071-Set-HashSet-LinkedHashSet-and-TreeSet/README.md) | 3 |
| 072 | [Map: HashMap, LinkedHashMap and TreeMap](Day-072-Map-HashMap-LinkedHashMap-and-TreeMap/README.md) | 3 |
| 073 | [Queue, Deque, Stack and PriorityQueue](Day-073-Queue-Deque-Stack-and-PriorityQueue/README.md) | 3 |
| 074 | [Iterator, ListIterator and ConcurrentModificationException](Day-074-Iterator-ListIterator-and-ConcurrentModificationException/README.md) | 3 |
| 075 | [Comparable and Comparator](Day-075-Comparable-and-Comparator/README.md) | 3 |
| 076 | [The Collections Utility Class and Immutable Collections](Day-076-The-Collections-Utility-Class-and-Immutable-Collections/README.md) | 3 |
| 077 | [Practice Day: Collections Problems](Day-077-Practice-Day-Collections-Problems/README.md) | 3 |

## Functional Programming (Day 78 – Day 84)

_Lambdas, method references, the built-in functional interfaces, the Stream API, Collectors (grouping, partitioning, joining), primitive streams, Optional and functional composition._

| Day | Topic | Files |
|-----|-------|-------|
| 078 | [Lambda Expressions](Day-078-Lambda-Expressions/README.md) | 3 |
| 079 | [Method References and Built-in Functional Interfaces](Day-079-Method-References-and-Built-in-Functional-Interfaces/README.md) | 3 |
| 080 | [The Stream API: Creating, Intermediate and Terminal Operations](Day-080-The-Stream-API-Creating-Intermediate-and-Terminal-Operations/README.md) | 3 |
| 081 | [Collectors: Grouping, Partitioning, Joining and toMap](Day-081-Collectors-Grouping-Partitioning-Joining-and-toMap/README.md) | 3 |
| 082 | [Primitive Streams and Parallel Streams](Day-082-Primitive-Streams-and-Parallel-Streams/README.md) | 3 |
| 083 | [Optional: Avoiding NullPointerException](Day-083-Optional-Avoiding-NullPointerException/README.md) | 3 |
| 084 | [Functional Programming Practice: Pipelines and Higher-Order Functions](Day-084-Functional-Programming-Practice-Pipelines-and-Higher-Order-Functions/README.md) | 3 |

## Useful Java APIs (Day 85 – Day 88)

_The java.time date and time API, BigDecimal and BigInteger for exact and huge numbers, Random, UUID, Objects, System and Runtime, locale-aware formatting and Properties._

| Day | Topic | Files |
|-----|-------|-------|
| 085 | [Date and Time: the java.time API](Day-085-Date-and-Time-the-java-time-API/README.md) | 3 |
| 086 | [BigDecimal and BigInteger](Day-086-BigDecimal-and-BigInteger/README.md) | 3 |
| 087 | [Random, UUID, Objects, System and Runtime](Day-087-Random-UUID-Objects-System-and-Runtime/README.md) | 3 |
| 088 | [Locale, NumberFormat and Properties Files](Day-088-Locale-NumberFormat-and-Properties-Files/README.md) | 3 |

## File Handling and I/O (Day 89 – Day 93)

_Paths and the Files class, reading and writing text files, byte and data streams, buffered I/O, serialization, CSV processing, directory walking and random access files._

| Day | Topic | Files |
|-----|-------|-------|
| 089 | [Paths, Files and Directories (java.nio.file)](Day-089-Paths-Files-and-Directories-java-nio-file/README.md) | 3 |
| 090 | [Reading and Writing Text Files](Day-090-Reading-and-Writing-Text-Files/README.md) | 3 |
| 091 | [Byte Streams, Buffered and Data Streams](Day-091-Byte-Streams-Buffered-and-Data-Streams/README.md) | 3 |
| 092 | [Serialization: Saving Objects](Day-092-Serialization-Saving-Objects/README.md) | 3 |
| 093 | [CSV Processing and a Mini Report Generator](Day-093-CSV-Processing-and-a-Mini-Report-Generator/README.md) | 3 |

## Multithreading and Concurrency (Day 94 – Day 101)

_Threads and their life cycle, race conditions and synchronized, wait/notify and producer-consumer, executors and futures, locks, atomic variables and concurrent collections, CountDownLatch and friends, CompletableFuture and virtual threads._

| Day | Topic | Files |
|-----|-------|-------|
| 094 | [Threads: Creating, Starting and Joining](Day-094-Threads-Creating-Starting-and-Joining/README.md) | 3 |
| 095 | [Race Conditions, synchronized and volatile](Day-095-Race-Conditions-synchronized-and-volatile/README.md) | 3 |
| 096 | [wait, notify and the Producer-Consumer Problem](Day-096-wait-notify-and-the-Producer-Consumer-Problem/README.md) | 3 |
| 097 | [Executors, Thread Pools, Callable and Future](Day-097-Executors-Thread-Pools-Callable-and-Future/README.md) | 3 |
| 098 | [Locks, Atomic Variables and Concurrent Collections](Day-098-Locks-Atomic-Variables-and-Concurrent-Collections/README.md) | 3 |
| 099 | [Synchronizers: CountDownLatch, CyclicBarrier, Semaphore and ThreadLocal](Day-099-Synchronizers-CountDownLatch-CyclicBarrier-Semaphore-and-ThreadLocal/README.md) | 3 |
| 100 | [CompletableFuture: Asynchronous Pipelines](Day-100-CompletableFuture-Asynchronous-Pipelines/README.md) | 3 |
| 101 | [Virtual Threads and Structured Thinking about Concurrency (Java 21)](Day-101-Virtual-Threads-and-Structured-Thinking-about-Concurrency-Java-21/README.md) | 3 |

## Advanced Java (Day 102 – Day 114)

_Annotations, reflection, JVM internals and garbage collection, the module system, networking with sockets and HTTP, JDBC, design patterns, unit testing, build tools, logging, and a tour of modern Java features._

| Day | Topic | Files |
|-----|-------|-------|
| 102 | [Annotations: Built-in and Custom](Day-102-Annotations-Built-in-and-Custom/README.md) | 3 |
| 103 | [Reflection: Inspecting and Using Classes at Run Time](Day-103-Reflection-Inspecting-and-Using-Classes-at-Run-Time/README.md) | 3 |
| 104 | [JVM Internals: Class Loading, Memory Areas and Garbage Collection](Day-104-JVM-Internals-Class-Loading-Memory-Areas-and-Garbage-Collection/README.md) | 3 |
| 105 | [The Java Platform Module System (JPMS)](Day-105-The-Java-Platform-Module-System-JPMS/README.md) | 3 |
| 106 | [Networking: Sockets, URLs and a TCP Client-Server](Day-106-Networking-Sockets-URLs-and-a-TCP-Client-Server/README.md) | 3 |
| 107 | [HTTP: A REST Server with HttpServer and Calls with HttpClient](Day-107-HTTP-A-REST-Server-with-HttpServer-and-Calls-with-HttpClient/README.md) | 3 |
| 108 | [JDBC: Connecting Java to a Database](Day-108-JDBC-Connecting-Java-to-a-Database/README.md) | 3 |
| 109 | [Design Patterns I: Creational Patterns](Day-109-Design-Patterns-I-Creational-Patterns/README.md) | 3 |
| 110 | [Design Patterns II: Structural and Behavioural Patterns](Day-110-Design-Patterns-II-Structural-and-Behavioural-Patterns/README.md) | 3 |
| 111 | [Unit Testing: Tests, JUnit 5 and Test-Driven Development](Day-111-Unit-Testing-Tests-JUnit-5-and-Test-Driven-Development/README.md) | 3 |
| 112 | [Build Tools: Maven, Gradle, JAR Files and Javadoc](Day-112-Build-Tools-Maven-Gradle-JAR-Files-and-Javadoc/README.md) | 3 |
| 113 | [Logging, Debugging and Writing Clean Java](Day-113-Logging-Debugging-and-Writing-Clean-Java/README.md) | 3 |
| 114 | [Modern Java Features Tour (Java 8 to 21) and JShell](Day-114-Modern-Java-Features-Tour-Java-8-to-21-and-JShell/README.md) | 3 |

## Interview Preparation (Day 115 – Day 118)

_Tricky output questions, core Java theory, collections and concurrency internals, Java 8 stream questions and the most common coding problems with clean solutions._

| Day | Topic | Files |
|-----|-------|-------|
| 115 | [Interview I: Predict the Output (Tricky Questions)](Day-115-Interview-I-Predict-the-Output-Tricky-Questions/README.md) | 3 |
| 116 | [Interview II: Core Java Theory Questions](Day-116-Interview-II-Core-Java-Theory-Questions/README.md) | 3 |
| 117 | [Interview III: Java 8 Streams and Collections Questions](Day-117-Interview-III-Java-8-Streams-and-Collections-Questions/README.md) | 3 |
| 118 | [Interview IV: Coding Problems with Clean Solutions](Day-118-Interview-IV-Coding-Problems-with-Clean-Solutions/README.md) | 3 |

---

Made with ❤️ by **Prasanna Kumar Pandey** · [github.com/prasanna-kumar-pandey](https://github.com/prasanna-kumar-pandey)
