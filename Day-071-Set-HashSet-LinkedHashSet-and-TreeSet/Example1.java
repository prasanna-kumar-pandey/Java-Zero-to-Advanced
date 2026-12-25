// Day 071 · Set: HashSet, LinkedHashSet and TreeSet
// The three Set implementations side by side
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Example1 {
    public static void main(String[] args) {
        List<String> visits = List.of("Shimla", "Agra", "Jaipur", "Agra", "Goa", "Shimla", "Amritsar");
        Set<String> hash = new HashSet<>(visits);
        Set<String> linked = new LinkedHashSet<>(visits);
        Set<String> tree = new TreeSet<>(visits);
        System.out.println("input        : " + visits);
        System.out.println("HashSet      : size " + hash.size() + " (no guaranteed order)");
        System.out.println("LinkedHashSet: " + linked + " (insertion order)");
        System.out.println("TreeSet      : " + tree + " (sorted)");
        System.out.println("add Goa again returns " + hash.add("Goa") + ", add Leh returns " + hash.add("Leh"));
    }
}
