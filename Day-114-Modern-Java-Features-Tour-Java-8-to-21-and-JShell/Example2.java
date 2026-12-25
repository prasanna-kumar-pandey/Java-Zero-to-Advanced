// Day 114 · Modern Java Features Tour (Java 8 to 21) and JShell
// Sequenced collections and other Java 21 API additions
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedMap;
import java.util.TreeSet;

public class Example2 {
    public static void main(String[] args) {
        List<String> stops = new ArrayList<>(List.of("Kurukshetra", "Pipli", "Shahabad", "Ambala"));
        System.out.println("first " + stops.getFirst() + ", last " + stops.getLast() + ", reversed " + stops.reversed());
        stops.addFirst("Thanesar");
        stops.removeLast();
        System.out.println("after addFirst/removeLast: " + stops);

        LinkedHashSet<Integer> set = new LinkedHashSet<>(List.of(3, 1, 4, 1, 5));
        System.out.println("set first " + set.getFirst() + ", last " + set.getLast() + ", reversed " + set.reversed());

        SequencedMap<String, Double> readings = new LinkedHashMap<>();
        readings.put("08:00", 41.2);
        readings.put("12:00", 63.5);
        readings.put("18:00", 72.9);
        System.out.println("first entry " + readings.firstEntry() + ", last " + readings.lastEntry() + ", pollFirst " + readings.pollFirstEntry() + " -> " + readings);

        TreeSet<String> sorted = new TreeSet<>(List.of("delta", "alpha", "charlie"));
        System.out.println("TreeSet getFirst " + sorted.getFirst() + ", reversed " + sorted.reversed());
        System.out.println("String.indexOf(ch, from, to) (21): " + "a-b-c-d".indexOf('-', 2, 7) + ", StringBuilder.repeat (21): " + new StringBuilder().repeat("ab", 3));
        System.out.println("Character.isEmoji (21): " + Character.isEmoji(0x1F600) + ", Math.clamp (21): " + Math.clamp(275, 180, 260));
    }
}
