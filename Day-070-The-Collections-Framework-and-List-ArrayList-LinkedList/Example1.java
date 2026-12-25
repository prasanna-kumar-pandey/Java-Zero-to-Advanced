// Day 070 · The Collections Framework and List (ArrayList, LinkedList)
// ArrayList: all the common operations
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>(List.of("Delhi", "Ambala", "Karnal"));
        cities.add("Panipat");
        cities.add(1, "Sonipat");
        System.out.println("list: " + cities + ", size " + cities.size());
        System.out.println("get(2): " + cities.get(2) + ", indexOf(Karnal): " + cities.indexOf("Karnal") + ", contains Agra? " + cities.contains("Agra"));
        cities.set(0, "New Delhi");
        cities.remove("Ambala");
        System.out.println("after set and remove: " + cities);
        cities.addAll(List.of("Kurukshetra", "Kaithal", "Jind"));
        cities.removeIf(c -> c.startsWith("K") && c.length() > 6);
        System.out.println("removeIf long K-names: " + cities);
        cities.replaceAll(String::toUpperCase);
        cities.sort(null);
        System.out.println("upper + sorted: " + cities);
        List<String> firstTwo = cities.subList(0, 2);
        System.out.println("subList(0,2): " + firstTwo);
        String[] arr = cities.toArray(new String[0]);
        System.out.println("as array length " + arr.length + ", isEmpty " + cities.isEmpty());
    }
}
