// Day 040 · The Character Class and Unicode
// Classifying characters in a password checker
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static String check(String pw) {
        int upper = 0, lower = 0, digit = 0, special = 0;
        for (char c : pw.toCharArray()) {
            if (Character.isUpperCase(c)) upper++;
            else if (Character.isLowerCase(c)) lower++;
            else if (Character.isDigit(c)) digit++;
            else if (!Character.isWhitespace(c)) special++;
        }
        int score = (pw.length() >= 8 ? 1 : 0) + (upper > 0 ? 1 : 0) + (lower > 0 ? 1 : 0) + (digit > 0 ? 1 : 0) + (special > 0 ? 1 : 0);
        String strength = score == 5 ? "STRONG" : score >= 3 ? "MEDIUM" : "WEAK";
        return String.format("%-14s U%d L%d D%d S%d -> %s", pw, upper, lower, digit, special, strength);
    }

    public static void main(String[] args) {
        for (String pw : new String[] {"abc", "password123", "Grid@2026", "NITK#ee77"}) System.out.println(check(pw));
    }
}
