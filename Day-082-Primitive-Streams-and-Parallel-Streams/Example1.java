// Day 082 · Primitive Streams and Parallel Streams
// IntStream and DoubleStream for numeric work
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.IntSummaryStatistics;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class Example1 {
    public static void main(String[] args) {
        System.out.println("primes below 60: " + IntStream.range(2, 60).filter(n -> IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(d -> n % d == 0)).boxed().toList());
        System.out.println("sum of squares 1..10 = " + IntStream.rangeClosed(1, 10).map(x -> x * x).sum());
        System.out.println("10! = " + IntStream.rangeClosed(1, 10).asLongStream().reduce(1, (a, b) -> a * b));

        int[] marks = {67, 82, 91, 45, 78, 88, 59};
        IntSummaryStatistics s = IntStream.of(marks).summaryStatistics();
        System.out.println("marks: " + s);

        double[] samples = IntStream.range(0, 200).mapToDouble(k -> 325 * Math.sin(2 * Math.PI * 50 * k / 10_000.0)).toArray();
        double rms = Math.sqrt(DoubleStream.of(samples).map(v -> v * v).average().orElse(0));
        System.out.printf("RMS of a 325 V peak sine from 200 samples = %.2f V (theory %.2f V)%n", rms, 325 / Math.sqrt(2));
        System.out.println("table: " + IntStream.rangeClosed(1, 5).mapToObj(i -> "7x" + i + "=" + 7 * i).toList());
    }
}
