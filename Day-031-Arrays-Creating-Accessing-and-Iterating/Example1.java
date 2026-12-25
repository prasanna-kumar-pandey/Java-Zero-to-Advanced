// Day 031 · Arrays: Creating, Accessing and Iterating
// Creating arrays, default values and length
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.Arrays;

public class Example1 {
    public static void main(String[] args) {
        int[] counts = new int[4];
        double[] readings = new double[3];
        boolean[] flags = new boolean[2];
        String[] names = new String[3];
        System.out.println(Arrays.toString(counts) + " " + Arrays.toString(readings) + " "
                + Arrays.toString(flags) + " " + Arrays.toString(names));

        int[] primes = {2, 3, 5, 7, 11, 13};
        System.out.println("length = " + primes.length + ", first = " + primes[0] + ", last = " + primes[primes.length - 1]);
        primes[2] = 99;
        System.out.println("after change: " + Arrays.toString(primes));

        try {
            System.out.println(primes[6]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("caught: " + e.getMessage());
        }
    }
}
