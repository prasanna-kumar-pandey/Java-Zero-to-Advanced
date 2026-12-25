// Day 072 · Map: HashMap, LinkedHashMap and TreeMap
// Grouping with computeIfAbsent and iterating entries
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Example2 {
    public static void main(String[] args) {
        String[][] students = {{"Aarav", "EE"}, {"Bhumi", "CS"}, {"Chirag", "EE"}, {"Disha", "ME"}, {"Esha", "CS"}, {"Farhan", "EE"}};
        Map<String, List<String>> byBranch = new LinkedHashMap<>();
        for (String[] s : students) byBranch.computeIfAbsent(s[1], k -> new ArrayList<>()).add(s[0]);

        for (Map.Entry<String, List<String>> e : byBranch.entrySet())
            System.out.println(e.getKey() + " (" + e.getValue().size() + "): " + e.getValue());

        Map<String, Integer> seats = new LinkedHashMap<>(Map.of("EE", 60));
        seats.putIfAbsent("EE", 999);                         // keeps 60
        seats.putIfAbsent("CS", 120);
        seats.compute("EE", (k, v) -> v == null ? 1 : v + 10);
        seats.forEach((branch, n) -> System.out.println("seats " + branch + " = " + n));
        System.out.println("keys " + seats.keySet() + ", values " + seats.values() + ", containsValue(120) " + seats.containsValue(120));
    }
}
