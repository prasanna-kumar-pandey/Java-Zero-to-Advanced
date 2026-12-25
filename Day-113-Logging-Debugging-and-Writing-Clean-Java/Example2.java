// Day 113 · Logging, Debugging and Writing Clean Java
// Reading stack traces and debugging a real bug
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.List;

public class Example2 {
    record Reading(String meter, Double kwh) { }

    static double average(List<Reading> readings) {
        double sum = 0;
        for (Reading r : readings) sum += r.kwh();          // BUG: unboxing a null kwh
        return sum / readings.size();
    }

    static double averageFixed(List<Reading> readings) {
        return readings.stream().filter(r -> r.kwh() != null).mapToDouble(Reading::kwh).average().orElse(0);
    }

    public static void main(String[] args) {
        List<Reading> data = List.of(new Reading("EM-1", 12.5), new Reading("EM-2", null), new Reading("EM-3", 9.5));
        try {
            System.out.println(average(data));
        } catch (NullPointerException e) {
            System.out.println("1. exception type   : " + e.getClass().getName());
            System.out.println("2. helpful message  : " + e.getMessage());
            StackTraceElement top = e.getStackTrace()[0];
            System.out.println("3. where it happened: " + top.getMethodName() + "(), line " + top.getLineNumber());
            System.out.println("4. fix: skip or report readings with missing values");
        }
        System.out.println("fixed average = " + averageFixed(data));
    }
}
