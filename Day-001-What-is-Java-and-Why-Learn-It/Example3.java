// Day 001 · What is Java and Why Learn It
// A first look at objects: a tiny class
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
