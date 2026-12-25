// Day 084 · Functional Programming Practice: Pipelines and Higher-Order Functions
// Event processing: windows and alerts with streams
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

record Event(int second, String sensor, double value) { }

public class Example3 {
    public static void main(String[] args) {
        List<Event> events = IntStream.range(0, 60)
            .mapToObj(s -> new Event(s, s % 3 == 0 ? "TEMP" : s % 3 == 1 ? "VOLT" : "CURR",
                    s % 3 == 0 ? 60 + s * 0.4 : s % 3 == 1 ? 230 + Math.sin(s) * 12 : 10 + (s % 7)))
            .toList();

        Map<Integer, Map<String, Double>> windows = events.stream().collect(Collectors.groupingBy(
            e -> e.second() / 15 * 15, TreeMap::new,
            Collectors.groupingBy(Event::sensor, TreeMap::new, Collectors.averagingDouble(Event::value))));
        windows.forEach((start, avg) -> System.out.printf("t=%2d-%2d s  %s%n", start, start + 14,
            avg.entrySet().stream().map(e -> String.format("%s %.1f", e.getKey(), e.getValue())).collect(Collectors.joining(" | "))));

        List<String> alerts = events.stream()
            .filter(e -> (e.sensor().equals("TEMP") && e.value() > 80) || (e.sensor().equals("VOLT") && Math.abs(e.value() - 230) > 10))
            .map(e -> "t=" + e.second() + " " + e.sensor() + "=" + String.format("%.1f", e.value()))
            .toList();
        System.out.println(alerts.size() + " alerts, first three: " + alerts.subList(0, Math.min(3, alerts.size())));
    }
}
