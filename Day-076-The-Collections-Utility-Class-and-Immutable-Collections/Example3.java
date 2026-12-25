// Day 076 · The Collections Utility Class and Immutable Collections
// Choosing the right collection: a quick benchmark of contains()
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Example3 {
    public static void main(String[] args) {
        int n = 20_000;
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) list.add(i * 3);
        Set<Integer> hash = new HashSet<>(list), tree = new TreeSet<>(list);

        long t0 = System.nanoTime();
        int found = 0;
        for (int i = 0; i < n; i++) if (list.contains(i)) found++;       // O(n) each
        long t1 = System.nanoTime();
        for (int i = 0; i < n; i++) if (hash.contains(i)) found++;       // O(1)
        long t2 = System.nanoTime();
        for (int i = 0; i < n; i++) if (tree.contains(i)) found++;       // O(log n)
        long t3 = System.nanoTime();
        System.out.println("found total " + found);
        System.out.println("HashSet faster than ArrayList: " + ((t2 - t1) < (t1 - t0)) + ", TreeSet faster than ArrayList: " + ((t3 - t2) < (t1 - t0)));
        System.out.println("""
                Rules of thumb:
                  need order + index      -> ArrayList
                  fast 'contains', unique -> HashSet (LinkedHashSet to keep order)
                  sorted unique           -> TreeSet
                  key lookup              -> HashMap (TreeMap if sorted keys needed)
                  FIFO / stack            -> ArrayDeque
                  always smallest first   -> PriorityQueue""");
    }
}
