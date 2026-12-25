// Day 022 · Nested Loops, Labelled break and continue
// Multiplication grid and pairs with a given sum
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        System.out.print("   |");
        for (int j = 1; j <= 9; j++) System.out.printf("%4d", j);
        System.out.println("\n---+" + "-".repeat(36));
        for (int i = 1; i <= 9; i++) {
            System.out.printf("%2d |", i);
            for (int j = 1; j <= 9; j++) System.out.printf("%4d", i * j);
            System.out.println();
        }

        int[] a = {3, 8, 1, 6, 5, 2, 7};
        System.out.print("pairs with sum 9:");
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                if (a[i] + a[j] == 9) System.out.print(" (" + a[i] + "," + a[j] + ")");
        System.out.println();
    }
}
