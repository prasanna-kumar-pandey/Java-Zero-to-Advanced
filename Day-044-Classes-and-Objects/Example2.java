// Day 044 · Classes and Objects
// Default values of fields and null references
// Run: java Example2.java        (or: javac Example2.java && java Example2)
class Student {
    String name;          // null
    int roll;             // 0
    double cgpa;          // 0.0
    boolean hostel;       // false
    char section;         // '\u0000'
}

public class Example2 {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println("name=" + s.name + " roll=" + s.roll + " cgpa=" + s.cgpa + " hostel=" + s.hostel + " section=" + (int) s.section);

        Student nobody = null;
        try {
            System.out.println(nobody.name);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        }
    }
}
