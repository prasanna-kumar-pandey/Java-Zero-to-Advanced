// Day 081 · Collectors: Grouping, Partitioning, Joining and toMap
// teeing and toCollection: two results in one pass
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Example3 {
    record Range(double min, double max) { }

    public static void main(String[] args) {
        List<Double> freq = List.of(50.02, 49.97, 50.05, 49.91, 50.00, 50.11, 49.95);
        Range r = freq.stream().collect(Collectors.teeing(
            Collectors.minBy(Double::compare), Collectors.maxBy(Double::compare),
            (mn, mx) -> new Range(mn.orElseThrow(), mx.orElseThrow())));
        System.out.println("frequency range: " + r + ", spread " + String.format("%.2f", r.max() - r.min()) + " Hz");

        double outsideShare = freq.stream().collect(Collectors.teeing(
            Collectors.filtering(f -> Math.abs(f - 50) > 0.05, Collectors.counting()),
            Collectors.counting(),
            (bad, all) -> 100.0 * bad / all));
        System.out.printf("readings outside 50 +/- 0.05 Hz: %.1f%%%n", outsideShare);

        TreeSet<String> sorted = List.of("delta", "alpha", "charlie", "bravo", "alpha").stream()
            .collect(Collectors.toCollection(TreeSet::new));
        System.out.println("toCollection(TreeSet::new): " + sorted);
    }
}
