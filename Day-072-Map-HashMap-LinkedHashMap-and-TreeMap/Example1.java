// Day 072 · Map: HashMap, LinkedHashMap and TreeMap
// Word frequency with merge and a sorted result
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Example1 {
    public static void main(String[] args) {
        String text = "the grid supplies power and the micro grid supplies power when the main grid fails";
        Map<String, Integer> freq = new HashMap<>();
        for (String w : text.split("\\s+")) freq.merge(w, 1, Integer::sum);     // add 1 or start at 1

        System.out.println("count of 'grid': " + freq.get("grid") + ", 'solar': " + freq.getOrDefault("solar", 0));
        System.out.println("sorted by word: " + new TreeMap<>(freq));

        freq.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
            .limit(3)
            .forEach(e -> System.out.println("  " + e.getKey() + " = " + e.getValue()));
    }
}
