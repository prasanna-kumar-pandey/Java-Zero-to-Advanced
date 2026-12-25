# Day 048 · Packages and Imports

_Object-Oriented Programming_

## Packages group related classes
```java
package com.campus.model;          // first statement in the file

public class Student { ... }
```
- The folder structure must match: `com/campus/model/Student.java`.
- Package names are lower case, usually a reversed domain: `in.ac.nitkkr.ee`.
- Classes in the same package see each other's package-private members.
- `java.lang` is imported automatically (String, Math, System…).

## Imports
```java
import com.campus.model.Student;   // one class
import java.util.*;                // all classes of a package (not sub-packages)
import static java.lang.Math.PI;   // static import: use PI directly
```
Same simple name in two packages (`java.util.Date` and `java.sql.Date`) → use the fully qualified name for one of them.

## Compiling and running packaged code
```
javac -d out com/campus/model/*.java com/campus/app/App.java
java -cp out com.campus.app.App
```
`-d out` puts compiled classes into matching folders; `-cp` (classpath) tells the JVM where to look. Build tools (Maven, Gradle) and IDEs do this for you. A **JAR** is a zip of packages: `jar cfe app.jar com.campus.app.App -C out .` → `java -jar app.jar`.

## Examples

### A model package and an app package  ([`com/campus/model/Student.java`](com/campus/model/Student.java))

```java
package com.campus.model;

public class Student {
    private final String name;
    private final int roll;
    double cgpa;                        // package-private: visible only inside com.campus.model

    public Student(String name, int roll, double cgpa) {
        this.name = name;
        this.roll = roll;
        this.cgpa = cgpa;
    }

    public String getName() { return name; }
    public int getRoll() { return roll; }
    public double getCgpa() { return cgpa; }

    @Override
    public String toString() { return roll + " " + name + " (" + cgpa + ")"; }
}
```

### A class in the same package can use package-private members  ([`com/campus/model/Department.java`](com/campus/model/Department.java))

```java
package com.campus.model;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private final String name;
    private final List<Student> students = new ArrayList<>();

    public Department(String name) { this.name = name; }

    public void admit(Student s) { students.add(s); }

    public void addGraceMarks(double points) {
        for (Student s : students) s.cgpa = Math.min(10, Math.round((s.cgpa + points) * 100) / 100.0);   // allowed: same package
    }

    public List<Student> getStudents() { return List.copyOf(students); }

    public String getName() { return name; }
}
```

### The application uses both through imports  ([`com/campus/app/App.java`](com/campus/app/App.java))

```java
// Compile: javac com/campus/model/Student.java com/campus/model/Department.java com/campus/app/App.java
// Main-Class: com.campus.app.App
package com.campus.app;

import com.campus.model.Department;
import com.campus.model.Student;

import static java.lang.Math.max;

public class App {
    public static void main(String[] args) {
        Department ee = new Department("Electrical Engineering");
        ee.admit(new Student("Kavya", 101, 8.7));
        ee.admit(new Student("Lakshay", 102, 7.9));
        ee.admit(new Student("Mehul", 103, 9.95));
        ee.addGraceMarks(0.1);
        double best = 0;
        for (Student s : ee.getStudents()) {
            System.out.println(s);
            best = max(best, s.getCgpa());
            // s.cgpa = 10;   error: cgpa is not public in Student; cannot be accessed from outside package
        }
        System.out.println(ee.getName() + " topper CGPA: " + best);
        System.out.println("class name: " + Student.class.getName());
    }
}
```

## Practice

1. Create packages `bank.model` and `bank.service`, and move an Account class into them.
2. Compile with `javac -d out` and run with `java -cp out`.
3. Package the app as a runnable JAR.
4. What is the difference between `import java.util.*;` and `import static java.lang.Math.*;`?

---

[⬅ Day 047](../Day-047-Encapsulation-and-Access-Modifiers/README.md) · [🏠 Home](../README.md) · [Day 049 ➡](../Day-049-Inheritance-and-super/README.md)
