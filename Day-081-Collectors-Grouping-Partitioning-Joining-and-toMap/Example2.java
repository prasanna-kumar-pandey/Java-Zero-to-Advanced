// Day 081 · Collectors: Grouping, Partitioning, Joining and toMap
// partitioningBy, joining, toMap and summary statistics
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

record Reading(String meter, String feeder, double kwh) { }

public class Example2 {
    public static void main(String[] args) {
        List<Reading> readings = List.of(
            new Reading("M1", "F-North", 412.5), new Reading("M2", "F-South", 98.0), new Reading("M3", "F-North", 260.2),
            new Reading("M4", "F-East", 731.9), new Reading("M5", "F-South", 155.4), new Reading("M6", "F-East", 48.3));

        Map<Boolean, List<String>> heavy = readings.stream()
            .collect(Collectors.partitioningBy(r -> r.kwh() > 200, Collectors.mapping(Reading::meter, Collectors.toList())));
        System.out.println("heavy users: " + heavy.get(true) + ", light users: " + heavy.get(false));

        String csv = readings.stream().map(Reading::meter).collect(Collectors.joining(",", "meters=[", "]"));
        System.out.println(csv);

        Map<String, Double> meterToKwh = readings.stream().collect(Collectors.toMap(Reading::meter, Reading::kwh));
        System.out.println("M4 -> " + meterToKwh.get("M4"));

        Map<String, Double> feederTotals = readings.stream()
            .collect(Collectors.toMap(Reading::feeder, Reading::kwh, Double::sum, TreeMap::new));   // merge duplicates
        System.out.println("feeder totals: " + feederTotals);

        DoubleSummaryStatistics st = readings.stream().collect(Collectors.summarizingDouble(Reading::kwh));
        System.out.printf("count %d, min %.1f, max %.1f, avg %.2f, sum %.1f%n", st.getCount(), st.getMin(), st.getMax(), st.getAverage(), st.getSum());

        try {
            readings.stream().collect(Collectors.toMap(Reading::feeder, Reading::kwh));            // duplicate keys!
        } catch (IllegalStateException e) {
            System.out.println("toMap without merge: " + e.getMessage().split(" \\(")[0]);
        }
    }
}
