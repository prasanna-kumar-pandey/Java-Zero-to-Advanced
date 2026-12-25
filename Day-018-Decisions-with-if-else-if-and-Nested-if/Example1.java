// Day 018 · Decisions with if, else-if and Nested if
// Grade calculator with an else-if ladder
// Run: java Example1.java        (or: javac Example1.java && java Example1)
// Input: 78.5
import java.util.Scanner;

public class Example1 {
    static String grade(double percent) {
        if (percent < 0 || percent > 100) return "INVALID";
        if (percent >= 90) return "O (Outstanding)";
        else if (percent >= 80) return "A+ (Excellent)";
        else if (percent >= 70) return "A (Very good)";
        else if (percent >= 60) return "B+ (Good)";
        else if (percent >= 50) return "B (Above average)";
        else if (percent >= 40) return "C (Pass)";
        else return "F (Fail)";
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Percentage: ");
        double p = in.nextDouble();
        System.out.println("\nGrade: " + grade(p));
        for (double t : new double[] {95, 81, 45.5, 39.9, 120})
            System.out.printf("%6.1f -> %s%n", t, grade(t));
    }
}
