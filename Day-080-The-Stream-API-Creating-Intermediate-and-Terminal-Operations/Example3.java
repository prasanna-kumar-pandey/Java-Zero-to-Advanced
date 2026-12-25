// Day 080 · The Stream API: Creating, Intermediate and Terminal Operations
// reduce, flatMap and a stream can be used only once
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;
import java.util.stream.Stream;

public class Example3 {
    public static void main(String[] args) {
        List<Integer> nums = List.of(4, 8, 15, 16, 23, 42);
        int sum = nums.stream().reduce(0, Integer::sum);
        int product = nums.stream().limit(4).reduce(1, (a, b) -> a * b);
        int max = nums.stream().reduce(Integer.MIN_VALUE, Integer::max);
        String joined = nums.stream().map(String::valueOf).reduce("", (a, b) -> a.isEmpty() ? b : a + "-" + b);
        System.out.println("sum " + sum + ", product of first four " + product + ", max " + max + ", joined " + joined);

        List<List<String>> timetable = List.of(List.of("Maths", "Java"), List.of("Machines", "Java", "Lab"), List.of("Power Systems"));
        System.out.println("flatMap: " + timetable.stream().flatMap(List::stream).distinct().sorted().toList());
        System.out.println("words from sentences: " + Stream.of("java is fast", "java is fun").flatMap(s -> Stream.of(s.split(" "))).distinct().toList());

        Stream<Integer> once = nums.stream();
        System.out.println("first use: count " + once.count());
        try {
            once.count();
        } catch (IllegalStateException e) {
            System.out.println("second use fails: " + e.getMessage());
        }
    }
}
