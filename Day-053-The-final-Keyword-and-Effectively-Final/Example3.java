// Day 053 · The final Keyword and Effectively Final
// Effectively final variables in lambdas
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;

public class Example3 {
    public static void main(String[] args) {
        double threshold = 253.0;                         // 230 V + 10%, effectively final (never reassigned)
        List<Double> readings = List.of(229.0, 255.1, 241.7, 262.4, 230.2);
        readings.stream().filter(v -> v > threshold).forEach(v -> System.out.println("over-voltage: " + v));

        int count = 0;
        for (double v : readings) if (v > threshold) count++;     // counting needs a normal loop:
        // readings.forEach(v -> { if (v > threshold) count++; });   error: count must be effectively final
        System.out.println(count + " readings above " + threshold);

        int[] box = {0};                                  // workaround: mutate an object, not the variable
        readings.forEach(v -> { if (v > threshold) box[0]++; });
        System.out.println("counted with an array box: " + box[0]);
    }
}
