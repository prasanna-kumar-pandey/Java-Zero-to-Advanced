// Day 072 · Map: HashMap, LinkedHashMap and TreeMap
// TreeMap as a sorted map: tariff slabs and time series
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.Map;
import java.util.TreeMap;

public class Example3 {
    public static void main(String[] args) {
        TreeMap<Integer, Double> slabs = new TreeMap<>();     // units from -> rate
        slabs.put(0, 3.0);
        slabs.put(101, 5.5);
        slabs.put(301, 7.8);
        slabs.put(501, 9.2);
        for (int units : new int[] {50, 150, 400, 900})
            System.out.println(units + " units fall in slab starting at " + slabs.floorKey(units) + " (rate " + slabs.floorEntry(units).getValue() + ")");

        TreeMap<String, Double> load = new TreeMap<>(Map.of("08:00", 42.0, "10:00", 55.5, "12:00", 61.2, "14:00", 58.0, "18:00", 71.4, "22:00", 39.9));
        System.out.println("peak window 10:00-14:00 " + load.subMap("10:00", true, "14:00", true));
        System.out.println("first " + load.firstEntry() + ", last " + load.lastEntry() + ", after 15:00 " + load.higherKey("15:00"));
        System.out.println("descending keys " + load.descendingKeySet());
    }
}
