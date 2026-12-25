// Day 082 · Primitive Streams and Parallel Streams
// Real data analysis with streams: monthly energy report
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

record DayUse(int day, String weekday, double kwh, double solarKwh) { }

public class Example3 {
    public static void main(String[] args) {
        String[] names = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        List<DayUse> month = IntStream.rangeClosed(1, 30)
            .mapToObj(d -> new DayUse(d, names[(d - 1) % 7], 18 + (d * 37 % 11) + ((d - 1) % 7 >= 5 ? 6 : 0), 10 + (d * 13 % 15)))
            .toList();

        double total = month.stream().mapToDouble(DayUse::kwh).sum();
        double solar = month.stream().mapToDouble(DayUse::solarKwh).sum();
        System.out.printf("total %.0f kWh, solar %.0f kWh (%.1f%% self-supplied)%n", total, solar, 100 * solar / total);

        Map<String, Double> byWeekday = month.stream().collect(Collectors.groupingBy(DayUse::weekday, LinkedHashMap::new, Collectors.averagingDouble(DayUse::kwh)));
        byWeekday.forEach((w, avg) -> System.out.printf("  %s avg %5.1f kWh %s%n", w, avg, "#".repeat((int) (avg / 2))));

        System.out.println("3 highest days: " + month.stream().sorted((a, b) -> Double.compare(b.kwh(), a.kwh())).limit(3).map(d -> d.day() + "(" + d.kwh() + ")").toList());
        System.out.println("days with net export: " + month.stream().filter(d -> d.solarKwh() > d.kwh()).count());
    }
}
