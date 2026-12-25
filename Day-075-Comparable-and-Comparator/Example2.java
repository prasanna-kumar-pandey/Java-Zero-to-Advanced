// Day 075 · Comparable and Comparator
// Comparator chains: sorting students many ways
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

record Student(String name, String branch, double cgpa, int year) { }

public class Example2 {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>(List.of(
            new Student("Pooja", "EE", 8.9, 3), new Student("Qasim", "CS", 9.2, 2),
            new Student("Riya", "EE", 9.4, 4), new Student("Sahil", "ME", 7.8, 3),
            new Student("Tanvi", "CS", 9.2, 4), new Student("Ujjwal", "EE", 8.9, 2)));

        list.sort(Comparator.comparing(Student::name));
        System.out.println("by name: " + list.stream().map(Student::name).toList());

        list.sort(Comparator.comparingDouble(Student::cgpa).reversed().thenComparing(Student::name));
        System.out.println("by cgpa desc, then name:");
        list.forEach(s -> System.out.println("  " + s));

        list.sort(Comparator.comparing(Student::branch).thenComparing(Student::year, Comparator.reverseOrder()));
        System.out.println("by branch, senior first: " + list.stream().map(s -> s.branch() + "-" + s.year() + "-" + s.name()).toList());
    }
}
