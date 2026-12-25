// Day 010 · Arithmetic Operators, Integer Division and Overflow
// Splitting amounts and String concatenation order
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        int totalSeconds = 100_000;
        System.out.printf("%d s = %d days %d h %d min %d s%n", totalSeconds,
                totalSeconds / 86_400, totalSeconds % 86_400 / 3600, totalSeconds % 3600 / 60, totalSeconds % 60);

        int amount = 2780;
        int[] notes = {2000, 500, 200, 100, 50, 20, 10};
        StringBuilder sb = new StringBuilder("Rs " + amount + " =");
        for (int note : notes) {
            if (amount >= note) {
                sb.append(" ").append(amount / note).append("x").append(note);
                amount %= note;
            }
        }
        System.out.println(sb);

        System.out.println("Total: " + 5 + 3);
        System.out.println("Total: " + (5 + 3));
        System.out.println(5 + 3 + " total");
    }
}
