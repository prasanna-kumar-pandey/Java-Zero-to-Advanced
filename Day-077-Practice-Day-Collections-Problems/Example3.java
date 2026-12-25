// Day 077 · Practice Day: Collections Problems
// A graph with BFS: fewest hops between substations
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Example3 {
    static final Map<String, List<String>> graph = new HashMap<>();

    static void connect(String a, String b) {
        graph.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
        graph.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
    }

    static List<String> shortestPath(String from, String to) {
        Map<String, String> parent = new HashMap<>();
        Queue<String> q = new ArrayDeque<>(List.of(from));
        parent.put(from, null);
        while (!q.isEmpty()) {
            String cur = q.poll();
            if (cur.equals(to)) break;
            for (String next : graph.getOrDefault(cur, List.of()))
                if (!parent.containsKey(next)) { parent.put(next, cur); q.offer(next); }
        }
        if (!parent.containsKey(to)) return List.of();
        List<String> path = new ArrayList<>();
        for (String at = to; at != null; at = parent.get(at)) path.add(at);
        Collections.reverse(path);
        return path;
    }

    public static void main(String[] args) {
        connect("Panipat", "Karnal");
        connect("Karnal", "Kurukshetra");
        connect("Kurukshetra", "Ambala");
        connect("Panipat", "Jind");
        connect("Jind", "Kaithal");
        connect("Kaithal", "Kurukshetra");
        connect("Ambala", "Yamunanagar");
        System.out.println("Panipat -> Yamunanagar: " + shortestPath("Panipat", "Yamunanagar"));
        System.out.println("Jind -> Ambala: " + shortestPath("Jind", "Ambala"));
        System.out.println("Jind -> Shimla: " + shortestPath("Jind", "Shimla"));
    }
}
