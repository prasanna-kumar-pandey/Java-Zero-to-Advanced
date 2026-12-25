// Day 038 · Important String Methods
// Lines, indent, chars and valueOf
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        String report = "line one\nline two\n\nline four";
        System.out.println("number of lines: " + report.lines().count());
        report.lines().filter(l -> !l.isBlank()).map(String::toUpperCase).forEach(System.out::println);
        System.out.print("indented:\n" + "alpha\nbeta\n".indent(4));

        String word = "Electrical";
        long vowels = word.toLowerCase().chars().filter(ch -> "aeiou".indexOf(ch) >= 0).count();
        System.out.println(word + " has " + vowels + " vowels");
        char[] letters = word.toCharArray();
        java.util.Arrays.sort(letters);
        System.out.println("sorted letters: " + new String(letters));

        String fromNumbers = String.valueOf(3.14) + String.valueOf(true) + String.valueOf(42) + String.valueOf(new char[] {'o', 'k'});
        System.out.println(fromNumbers);
        System.out.println("%s scored %d (%.1f%%)".formatted("Charu", 456, 91.2));
    }
}
