# Day 092 · Serialization: Saving Objects

_File Handling and I/O_

## Turning objects into bytes
```java
class Student implements Serializable {        // marker interface
    private static final long serialVersionUID = 1L;
    String name;
    transient String password;                 // transient: NOT saved
}
try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(p))) { out.writeObject(s); }
try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(p))) { Student s = (Student) in.readObject(); }
```
- The whole **object graph** is saved (fields that are objects must be Serializable too).
- `static` and `transient` fields are not serialized; after reading, transient fields get default values.
- **serialVersionUID** identifies the class version; a mismatch → `InvalidClassException`. Always declare it.
- Records are serializable too (if they implement Serializable) and are rebuilt through their canonical constructor.

## Cautions
Never deserialize data from untrusted sources (security risk). For data exchange prefer text formats like **JSON** or CSV (libraries: Jackson, Gson). Java serialization is fine for local caches and learning.

## Examples

### Example 1: Serializing an object graph with a transient field  ([`Example1.java`](Example1.java))

```java
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    final String code;
    final int credits;
    Course(String code, int credits) { this.code = code; this.credits = credits; }
    @Override public String toString() { return code + "(" + credits + ")"; }
}

class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    static String college = "NIT Kurukshetra";        // static: not part of the object
    final String name;
    final ArrayList<Course> courses = new ArrayList<>();   // a concrete Serializable type (List itself is not Serializable)
    transient String sessionToken;                      // transient: skipped
    Student(String name) { this.name = name; }
}

public class Example1 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Student s = new Student("Ekansh");
        s.courses.add(new Course("EE-301", 4));
        s.courses.add(new Course("CS-210", 3));
        s.sessionToken = "abc123";
        Path file = Path.of("student.ser");
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
            out.writeObject(s);
        }
        System.out.println("saved " + Files.size(file) + " bytes");

        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            Student back = (Student) in.readObject();
            System.out.println("name " + back.name + ", courses " + back.courses + ", token " + back.sessionToken + " (transient)");
            System.out.println("same object? " + (back == s) + ", equal content? " + back.courses.toString().equals(s.courses.toString()));
        }
        Files.delete(file);
    }
}
```

### Example 2: Saving and loading a list of records as an application state file  ([`Example2.java`](Example2.java))

```java
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

record Expense(String date, String category, double amount) implements Serializable { }

public class Example2 {
    static final Path STORE = Path.of("expenses.ser");

    static void save(List<Expense> list) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(STORE))) {
            out.writeObject(new ArrayList<>(list));
        }
    }

    @SuppressWarnings("unchecked")                   // the cast from Object cannot be checked by the compiler
    static List<Expense> load() throws IOException, ClassNotFoundException {
        if (!Files.exists(STORE)) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(STORE))) {
            return (List<Expense>) in.readObject();
        }
    }

    public static void main(String[] args) throws Exception {
        List<Expense> list = load();
        System.out.println("first run, loaded " + list.size());
        list.add(new Expense("2026-11-24", "food", 240));
        list.add(new Expense("2026-11-25", "books", 899));
        save(list);

        List<Expense> again = load();                        // "second run"
        again.add(new Expense("2026-11-26", "travel", 150));
        save(again);
        List<Expense> finalList = load();
        System.out.println("after two runs: " + finalList.size() + " expenses, total Rs " + finalList.stream().mapToDouble(Expense::amount).sum());
        finalList.forEach(System.out::println);
        Files.delete(STORE);
    }
}
```

### Example 3: What gets saved: a non-serializable field fails, transient fixes it  ([`Example3.java`](Example3.java))

```java
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Connection { }                                  // NOT Serializable

class BadSession implements Serializable {
    private static final long serialVersionUID = 1L;
    @SuppressWarnings("serial")                       // javac warns: non-serializable field in a serializable class
    Connection conn = new Connection();
}

class GoodSession implements Serializable {
    private static final long serialVersionUID = 1L;
    String user = "prasanna";
    transient Connection conn = new Connection();     // re-create after loading
    int loginCount = 3;
}

public class Example3 {
    static byte[] toBytes(Object o) throws IOException {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(b)) { out.writeObject(o); }
        return b.toByteArray();
    }

    public static void main(String[] args) throws Exception {
        try {
            toBytes(new BadSession());
        } catch (NotSerializableException e) {
            System.out.println("NotSerializableException: " + e.getMessage());
        }
        byte[] bytes = toBytes(new GoodSession());
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bytes))) {
            GoodSession g = (GoodSession) in.readObject();
            System.out.println("restored user " + g.user + ", logins " + g.loginCount + ", conn " + g.conn + " (transient -> null)");
        }
    }
}
```

## Practice

1. Save a bank's list of accounts on exit and load it on start.
2. Mark a password field `transient` and show it is null after loading.
3. Change the `serialVersionUID` after saving and try to load the file.
4. Why is deserializing untrusted data dangerous?

---

[⬅ Day 091](../Day-091-Byte-Streams-Buffered-and-Data-Streams/README.md) · [🏠 Home](../README.md) · [Day 093 ➡](../Day-093-CSV-Processing-and-a-Mini-Report-Generator/README.md)
