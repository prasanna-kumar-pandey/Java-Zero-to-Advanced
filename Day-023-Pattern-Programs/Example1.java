// Day 023 · Pattern Programs
// Star patterns with loops and with String.repeat
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        int n = 5;
        System.out.println("Pyramid:");
        for (int i = 1; i <= n; i++)
            System.out.println(" ".repeat(n - i) + "*".repeat(2 * i - 1));

        System.out.println("Diamond:");
        for (int i = 1; i <= n; i++) System.out.println(" ".repeat(n - i) + "* ".repeat(i));
        for (int i = n - 1; i >= 1; i--) System.out.println(" ".repeat(n - i) + "* ".repeat(i));

        System.out.println("Hollow rectangle:");
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 10; j++)
                System.out.print(i == 1 || i == 4 || j == 1 || j == 10 ? "#" : " ");
            System.out.println();
        }

        System.out.println("Hourglass:");
        for (int i = n; i >= 1; i--) System.out.println(" ".repeat(n - i) + "*".repeat(2 * i - 1));
        for (int i = 2; i <= n; i++) System.out.println(" ".repeat(n - i) + "*".repeat(2 * i - 1));
    }
}
