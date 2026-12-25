// Day 069 · Bounded Types and Wildcards
// A generic bounded class: statistics for any numeric type
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.ArrayList;
import java.util.List;

class Stats<N extends Number> {
    private final List<N> values = new ArrayList<>();

    void add(N value) { values.add(value); }

    double mean() { return values.stream().mapToDouble(Number::doubleValue).average().orElse(Double.NaN); }

    double stdDev() {
        double m = mean();
        return Math.sqrt(values.stream().mapToDouble(v -> Math.pow(v.doubleValue() - m, 2)).average().orElse(0));
    }

    boolean sameMeanAs(Stats<?> other) { return Math.abs(mean() - other.mean()) < 1e-9; }   // any Stats
}

public class Example3 {
    public static void main(String[] args) {
        Stats<Integer> marks = new Stats<>();
        for (int m : new int[] {62, 75, 88, 91, 70}) marks.add(m);
        Stats<Double> freq = new Stats<>();
        for (double f : new double[] {49.98, 50.01, 50.03, 49.97}) freq.add(f);
        System.out.printf("marks mean %.2f sd %.2f%n", marks.mean(), marks.stdDev());
        System.out.printf("frequency mean %.4f sd %.4f%n", freq.mean(), freq.stdDev());
        Stats<Long> l = new Stats<>();
        l.add(77L); l.add(80L);
        System.out.println("same mean as marks? " + marks.sameMeanAs(new Stats<Integer>()) + ", " + l.mean());
        // Stats<String> s;   error: String is not within the bound Number
    }
}
