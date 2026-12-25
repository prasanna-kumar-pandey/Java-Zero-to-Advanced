// Day 066 · try-with-resources, Assertions and Best Practices
// Assertions and good vs bad exception handling
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;

public class Example3 {
    static double powerFactor(double realKw, double apparentKva) {
        if (apparentKva <= 0) throw new IllegalArgumentException("apparent power must be > 0");   // validate input
        double pf = realKw / apparentKva;
        assert pf <= 1.0 : "power factor > 1 means bad measurements: " + pf;                    // internal check
        return pf;
    }

    static int parseOrDefault(String s, int fallback) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {          // specific, and the fallback is a real decision
            return fallback;
        }
    }

    public static void main(String[] args) {
        boolean enabled = false;
        assert enabled = true;                       // trick: this assignment only happens with -ea
        System.out.println("assertions enabled? " + enabled + " (run with: java -ea ... to enable)");
        System.out.printf("pf = %.3f%n", powerFactor(8.5, 10));
        System.out.printf("pf from bad data = %.3f (no AssertionError because assertions are off)%n", powerFactor(12, 10));

        List<String> raw = List.of("12", "x", "30");
        int sum = 0;
        for (String s : raw) sum += parseOrDefault(s, 0);
        System.out.println("sum with defaults = " + sum);
        // BAD: catch (Exception e) { }   -- swallows every problem silently. Never do this.
    }
}
