// Day 040 · The Character Class and Unicode
// Unicode: Hindi text, emoji and code points
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        String hindi = "भारत";           // भारत
        System.out.println("Hindi word: " + hindi + ", chars: " + hindi.length());
        for (char c : hindi.toCharArray()) System.out.printf("U+%04X ", (int) c);
        System.out.println();

        String smile = "ok 😀";                     // emoji outside the 16-bit range
        System.out.println("length() = " + smile.length() + ", codePointCount = " + smile.codePointCount(0, smile.length()));
        smile.codePoints().forEach(cp -> System.out.printf("U+%X ", cp));
        System.out.println();
        System.out.println("'A' + 1 = " + ('A' + 1) + ", (char) ('A' + 1) = " + (char) ('A' + 1));
        System.out.println("Character.isLetter on Hindi: " + Character.isLetter('भ'));
    }
}
