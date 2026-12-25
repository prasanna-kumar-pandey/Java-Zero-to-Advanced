// Day 111 · Unit Testing: Tests, JUnit 5 and Test-Driven Development
// Test-driven development: building a password validator test-first
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    // Step 3 (refactor): the final implementation that makes every test below pass
    static List<String> problems(String pw) {
        List<String> p = new ArrayList<>();
        if (pw == null || pw.length() < 8) p.add("at least 8 characters");
        if (pw != null && pw.chars().noneMatch(Character::isDigit)) p.add("a digit");
        if (pw != null && pw.chars().noneMatch(Character::isUpperCase)) p.add("an uppercase letter");
        if (pw != null && pw.chars().allMatch(Character::isLetterOrDigit)) p.add("a symbol");
        return p;
    }

    static int run = 0, failures = 0;

    static void check(String name, boolean condition) {          // tiny assertion helper
        run++;
        if (!condition) { failures++; System.out.println("  FAIL " + name); }
    }

    public static void main(String[] args) {
        // Step 1 (red): these tests were written before problems() existed
        check("null is invalid", !problems(null).isEmpty());
        check("short password", problems("Ab1!").contains("at least 8 characters"));
        check("needs a digit", problems("Abcdefg!").contains("a digit"));
        check("needs uppercase", problems("abcdefg1!").contains("an uppercase letter"));
        check("needs symbol", problems("Abcdefg1").contains("a symbol"));
        check("strong password passes", problems("Grid@2026").isEmpty());
        check("problems are all reported", problems("abc").size() == 4);
        // Step 2 (green): code was added until all of them passed
        System.out.println(run + " tests run, " + failures + " failures");
        System.out.println("problems for 'hello': " + problems("hello"));
    }
}
