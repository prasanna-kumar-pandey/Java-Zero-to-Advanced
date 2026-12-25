// Day 042 · Regular Expressions
// replaceAll with groups, split and case-insensitive matching
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.Arrays;
import java.util.regex.Pattern;

public class Example3 {
    public static void main(String[] args) {
        String date = "26/11/2026";
        System.out.println("dd/mm/yyyy -> yyyy-mm-dd: " + date.replaceAll("(\\d{2})/(\\d{2})/(\\d{4})", "$3-$2-$1"));
        System.out.println("collapse spaces: [" + "too    many     spaces".replaceAll("\\s+", " ") + "]");
        System.out.println("mask card: " + "4111222233334444".replaceAll("\\d(?=\\d{4})", "*"));
        System.out.println("split on , ; or |: " + Arrays.toString("a,b;c|d , e".split("\\s*[,;|]\\s*")));
        System.out.println("camelCase -> snake_case: " + "totalHarmonicDistortion".replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase());

        Pattern java = Pattern.compile("java", Pattern.CASE_INSENSITIVE);
        System.out.println("JAVA found: " + java.matcher("I love JAVA").find() + ", inline flag: " + "JaVa".matches("(?i)java"));
        System.out.println("count of digits: " + "R2D2 and C3PO".replaceAll("\\D", "").length());
    }
}
