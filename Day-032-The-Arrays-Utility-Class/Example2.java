// Day 032 · The Arrays Utility Class
// Comparing arrays, asList and streams
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Arrays;
import java.util.List;

public class Example2 {
    public static void main(String[] args) {
        int[] x = {1, 2, 3}, y = {1, 2, 3}, z = {1, 2, 4};
        System.out.println("x == y          : " + (x == y));
        System.out.println("equals(x, y)    : " + Arrays.equals(x, y));
        System.out.println("compare(x, z)   : " + Arrays.compare(x, z) + ", mismatch at " + Arrays.mismatch(x, z));

        int[][] m1 = {{1, 2}, {3, 4}}, m2 = {{1, 2}, {3, 4}};
        System.out.println("deepEquals      : " + Arrays.deepEquals(m1, m2) + ", deepToString " + Arrays.deepToString(m1));

        List<String> phases = Arrays.asList("R", "Y", "B");
        System.out.println("asList          : " + phases + " (fixed size: set allowed, add not)");

        int[] marks = {72, 88, 95, 61, 79};
        System.out.println("stream sum      : " + Arrays.stream(marks).sum());
        System.out.println("stream average  : " + Arrays.stream(marks).average().orElse(0));
        System.out.println("stream max      : " + Arrays.stream(marks).max().getAsInt());
        System.out.println("count >= 75     : " + Arrays.stream(marks).filter(m -> m >= 75).count());
    }
}
