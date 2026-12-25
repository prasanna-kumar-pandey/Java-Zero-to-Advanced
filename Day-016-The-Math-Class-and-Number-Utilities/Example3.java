// Day 016 · The Math Class and Number Utilities
// Random numbers: Math.random, Random with a seed, dice statistics
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.Random;

public class Example3 {
    public static void main(String[] args) {
        int dice = (int) (Math.random() * 6) + 1;               // 1..6
        System.out.println("Math.random dice roll is between 1 and 6: " + (dice >= 1 && dice <= 6));

        Random r = new Random(42);                               // seed: same sequence every run
        int[] count = new int[7];
        for (int i = 0; i < 60_000; i++) count[r.nextInt(6) + 1]++;
        for (int face = 1; face <= 6; face++)
            System.out.printf("face %d: %5d %s%n", face, count[face], "#".repeat(count[face] / 500));

        System.out.printf("random double in [10, 20): %.3f%n", 10 + new Random(7).nextDouble() * 10);
        System.out.println("Gaussian noise sample: " + String.format("%.4f", new Random(1).nextGaussian()));
    }
}
