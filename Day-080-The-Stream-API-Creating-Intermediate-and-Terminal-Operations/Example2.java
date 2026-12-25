// Day 080 · The Stream API: Creating, Intermediate and Terminal Operations
// Creating streams in different ways, and laziness
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Example2 {
    public static void main(String[] args) {
        System.out.println("Stream.of     : " + Stream.of("R", "Y", "B").map(p -> p + "-phase").toList());
        System.out.println("Arrays.stream : " + Arrays.stream(new int[] {3, 1, 4, 1, 5}).sorted().boxed().toList());
        System.out.println("range         : " + IntStream.range(0, 5).boxed().toList() + ", rangeClosed sum " + IntStream.rangeClosed(1, 100).sum());
        System.out.println("iterate x2    : " + Stream.iterate(1, x -> x * 2).limit(11).toList());
        System.out.println("iterate pred  : " + Stream.iterate(1, x -> x < 200, x -> x * 3).toList());
        System.out.println("generate      : " + Stream.generate(() -> "ok").limit(3).toList());
        System.out.println("chars         : " + "volt".chars().mapToObj(c -> (char) c).toList());
        System.out.println("takeWhile     : " + Stream.of(2, 4, 6, 7, 8, 10).takeWhile(x -> x % 2 == 0).toList()
                + ", dropWhile " + Stream.of(2, 4, 6, 7, 8, 10).dropWhile(x -> x % 2 == 0).toList());

        System.out.println("laziness: only as many elements as needed are processed:");
        int first = Stream.of(5, 12, 8, 30, 2)
            .peek(x -> System.out.println("  looking at " + x))
            .filter(x -> x > 10)
            .findFirst().orElse(-1);
        System.out.println("first > 10 = " + first);
    }
}
