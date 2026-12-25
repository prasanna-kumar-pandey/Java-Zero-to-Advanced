// Day 115 · Interview I: Predict the Output (Tricky Questions)
// Strings, operators and type promotion
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static void q(int n, String question, Object answer, String why) {
        System.out.printf("Q%d. %-38s -> %-14s %s%n", n, question, answer, why);
    }

    public static void main(String[] args) {
        q(1, "1 + 2 + \"3\" + 4 + 5", 1 + 2 + "3" + 4 + 5, "left to right: 3, then string");
        q(2, "'a' + 'b' + \"c\"", 'a' + 'b' + "c", "chars add as ints first (97+98)");
        q(3, "\"\" + 'a' + 'b'", "" + 'a' + 'b', "string first -> concatenation");
        q(4, "7 / 2 * 2.0", 7 / 2 * 2.0, "int division first: 3 * 2.0");
        q(5, "(int) 'A' + 1", (int) 'A' + 1, "char code of A is 65");
        q(6, "Integer.MAX_VALUE + 1", Integer.MAX_VALUE + 1, "overflow wraps around");
        q(7, "0.1 + 0.2 == 0.3", 0.1 + 0.2 == 0.3, "binary floating point");
        q(8, "10 % -3 and -10 % 3", (10 % -3) + " and " + (-10 % 3), "sign follows the dividend");
        q(9, "(byte) 200", (byte) 200, "200 - 256");
        q(10, "1.0 / 0 and 0.0 / 0", (1.0 / 0) + " " + (0.0 / 0), "no exception for doubles");
        q(11, "Math.round(-2.5) and Math.round(2.5)", Math.round(-2.5) + " " + Math.round(2.5), "rounds half up (toward +inf)");
        q(12, "\"Java\".substring(1, 3)", "Java".substring(1, 3), "end index excluded");
        int x = 5;
        x = x++ + ++x;
        q(13, "x = 5; x = x++ + ++x", x, "5 + 7");
        q(14, "true ^ true || false", true ^ true || false, "XOR binds tighter than ||");
    }
}
