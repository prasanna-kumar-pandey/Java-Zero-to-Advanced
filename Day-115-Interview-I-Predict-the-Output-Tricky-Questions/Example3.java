// Day 115 · Interview I: Predict the Output (Tricky Questions)
// Loops, switch, recursion and exceptions puzzles
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    static int count = 0;
    static int f(int n) { count++; return n <= 1 ? n : f(n - 1) + f(n - 2); }

    @SuppressWarnings("fallthrough")
    static String grade(int g) {
        String r = "";
        switch (g) {
            case 1: r += "A";
            case 2: r += "B";
            case 3: r += "C"; break;
            default: r += "D";
        }
        return r;
    }

    static String exceptions() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("try ");
            throw new IllegalStateException();
        } catch (RuntimeException e) {
            sb.append("catch ");
        } finally {
            sb.append("finally ");
        }
        return sb.append("after").toString();
    }

    public static void main(String[] args) {
        int i = 0;
        for (; i < 10; i += 3) { }
        System.out.println("Q1. for (i = 0; i < 10; i += 3) {} -> i = " + i + "   (0, 3, 6, 9, 12 stops)");

        int loops = 0;
        for (byte b = 120; b > 0 && loops < 1000; b++) loops++;
        System.out.println("Q2. byte b from 120 while b > 0, b++ -> " + loops + " loops   (overflows to -128 after 127)");

        System.out.println("Q3. switch fall-through grade(1) = " + grade(1) + ", grade(2) = " + grade(2) + ", grade(9) = " + grade(9));
        System.out.println("Q4. calls made by naive fib(10) = " + (f(10) == 55 ? count : -1) + "   (exponential)");
        System.out.println("Q5. try/catch/finally order: " + exceptions());

        String s = null;
        System.out.println("Q6. null + \"x\" = " + (s + "x") + "   (null becomes \"null\" in concatenation)");
        int[] arr = new int[3];
        System.out.println("Q7. default int array element = " + arr[1] + ", default String array element = " + (new String[1])[0]);
        long big = 1_000_000 * 1_000_000;
        long right = 1_000_000L * 1_000_000;
        System.out.println("Q8. 1_000_000 * 1_000_000 as int math = " + big + ", with L = " + right);
    }
}
