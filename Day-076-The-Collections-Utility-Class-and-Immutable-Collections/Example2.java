// Day 076 · The Collections Utility Class and Immutable Collections
// Immutable vs unmodifiable view vs fixed-size list
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Example2 {
    static void tryAdd(String label, List<String> list) {
        try { list.add("new"); System.out.println(label + ": add worked -> " + list); }
        catch (UnsupportedOperationException e) { System.out.println(label + ": add NOT allowed"); }
    }

    public static void main(String[] args) {
        List<String> backing = new ArrayList<>(List.of("a", "b"));
        List<String> view = Collections.unmodifiableList(backing);
        List<String> copy = List.copyOf(backing);
        List<String> fixed = Arrays.asList("x", "y");

        tryAdd("List.of        ", List.of("a"));
        tryAdd("unmodifiable   ", view);
        tryAdd("Arrays.asList  ", fixed);
        fixed.set(0, "X");
        System.out.println("Arrays.asList set works: " + fixed);

        backing.add("c");
        System.out.println("view sees backing change: " + view + ", copy does not: " + copy);

        try { List.of("a", null); } catch (NullPointerException e) { System.out.println("List.of rejects null"); }
        try { Map.of("k", 1, "k", 2); } catch (IllegalArgumentException e) { System.out.println("Map.of rejects duplicate keys"); }
        Map<String, Integer> m = Map.ofEntries(Map.entry("R", 1), Map.entry("Y", 2), Map.entry("B", 3));
        System.out.println("Map.ofEntries size " + m.size());
    }
}
