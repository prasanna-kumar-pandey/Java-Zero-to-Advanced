// Day 025 · Practice Day: Games and Menu Programs with Loops
// Number guessing game with a score
// Run: java Example1.java        (or: javac Example1.java && java Example1)
// Input: 50
// Input: 75
// Input: 88
// Input: 81
// Input: 78
// Input: 77
import java.util.Random;
import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int secret = new Random(2025).nextInt(100) + 1;   // new Random() for a different number each time
        int tries = 0, low = 1, high = 100;
        System.out.println("Guess my number between 1 and 100!");
        while (in.hasNextInt()) {
            int g = in.nextInt();
            tries++;
            if (g == secret) {
                System.out.printf("%d: correct in %d tries! Score %d%n", g, tries, Math.max(0, 110 - tries * 10));
                return;
            }
            if (g < secret) low = Math.max(low, g + 1); else high = Math.min(high, g - 1);
            System.out.printf("%d: too %s (try %d-%d)%n", g, g < secret ? "low" : "high", low, high);
        }
        System.out.println("out of guesses, it was " + secret);
    }
}
