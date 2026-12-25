// Day 040 · The Character Class and Unicode
// Character arithmetic: frequency, Caesar cipher and digit sums
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        String text = "microgrid controller";
        int[] freq = new int[26];
        for (char c : text.toCharArray()) if (Character.isLetter(c)) freq[c - 'a']++;
        StringBuilder f = new StringBuilder();
        for (int i = 0; i < 26; i++) if (freq[i] > 0) f.append((char) ('a' + i)).append(freq[i]).append(' ');
        System.out.println("frequencies: " + f);

        int shift = 3;
        StringBuilder enc = new StringBuilder();
        for (char c : "Attack at Dawn".toCharArray()) {
            if (Character.isUpperCase(c)) enc.append((char) ('A' + (c - 'A' + shift) % 26));
            else if (Character.isLowerCase(c)) enc.append((char) ('a' + (c - 'a' + shift) % 26));
            else enc.append(c);
        }
        System.out.println("Caesar +3: " + enc);

        String digits = "4096-2048";
        int sum = 0;
        for (char c : digits.toCharArray()) if (Character.isDigit(c)) sum += c - '0';
        System.out.println("digit sum of " + digits + " = " + sum + ", getNumericValue('7') = " + Character.getNumericValue('7'));
    }
}
