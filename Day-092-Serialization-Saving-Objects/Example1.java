// Day 092 · Serialization: Saving Objects
// Serializing an object graph with a transient field
// Run: java Example1.java        (or: javac Example1.java && java Example1)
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
