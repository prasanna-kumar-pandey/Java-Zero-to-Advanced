// Day 057 · Records (Java 16)
// Records implementing interfaces, with defensive copies
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

record Student(String name, int roll, List<Integer> marks) implements Comparable<Student> {
    Student {
        marks = List.copyOf(marks);                         // freeze the list: real immutability
    }

    double average() { return marks.stream().mapToInt(Integer::intValue).average().orElse(0); }

    public int compareTo(Student o) { return Integer.compare(roll, o.roll); }
}

public class Example2 {
    public static void main(String[] args) {
        List<Integer> m = new ArrayList<>(List.of(78, 85, 91));
        Student a = new Student("Vani", 12, m);
        m.add(10);                                          // does not affect the record
        List<Student> list = new ArrayList<>(List.of(a, new Student("Uday", 7, List.of(66, 72, 80)), new Student("Tara", 9, List.of(95, 92, 89))));
        list.sort(null);                                     // natural order (compareTo by roll)
        list.forEach(s -> System.out.printf("%-5s roll %2d avg %.2f marks %s%n", s.name(), s.roll(), s.average(), s.marks()));
        list.sort(Comparator.comparingDouble(Student::average).reversed());
        System.out.println("topper: " + list.get(0).name());
        try { a.marks().add(100); } catch (UnsupportedOperationException e) { System.out.println("marks list cannot be changed"); }
    }
}
