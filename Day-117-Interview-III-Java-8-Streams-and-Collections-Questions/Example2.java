// Day 117 · Interview III: Java 8 Streams and Collections Questions
// Collections questions: choosing structures and their complexity
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Example2 {
    public static void main(String[] args) {
        System.out.println("""
                Operation complexity (average):
                  ArrayList    get O(1)   add end O(1)*   insert middle O(n)   contains O(n)
                  LinkedList   get O(n)   add ends O(1)   insert at node O(1)  contains O(n)
                  HashMap      get/put O(1)   ordering: none
                  LinkedHashMap get/put O(1)  ordering: insertion or access (LRU)
                  TreeMap      get/put O(log n)  ordering: sorted keys
                  PriorityQueue offer/poll O(log n)  peek O(1)
                  ArrayDeque   push/pop/offer/poll O(1)
                """);
        Map<String, Integer> hash = new HashMap<>(), linked = new LinkedHashMap<>(), tree = new TreeMap<>();
        for (String k : new String[] {"zeta", "alpha", "mu", "beta"}) { hash.put(k, k.length()); linked.put(k, k.length()); tree.put(k, k.length()); }
        System.out.println("LinkedHashMap keeps insertion order: " + linked.keySet());
        System.out.println("TreeMap keeps keys sorted         : " + tree.keySet());
        System.out.println("HashMap has all keys (order not guaranteed): " + hash.keySet().containsAll(tree.keySet()));

        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 1; i <= 3; i++) stack.push(i);
        System.out.println("ArrayDeque as stack pops: " + stack.pop() + " " + stack.pop() + " " + stack.pop());
        Map<String, Integer> withNull = new HashMap<>();
        withNull.put(null, 1);
        System.out.println("HashMap allows one null key: " + withNull.get(null));
        try { new TreeMap<String, Integer>().put(null, 1); } catch (NullPointerException e) { System.out.println("TreeMap rejects null keys (needs compareTo)"); }
    }
}
