// Day 077 · Practice Day: Collections Problems
// Two-sum and group anagrams
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Example1 {
    static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> seen = new HashMap<>();            // value -> index
        for (int i = 0; i < a.length; i++) {
            Integer j = seen.get(target - a[i]);
            if (j != null) return new int[] {j, i};
            seen.put(a[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        int[] prices = {120, 450, 300, 75, 980, 525};
        System.out.println("two items costing 600: indexes " + Arrays.toString(twoSum(prices, 600)));

        String[] words = {"listen", "silent", "enlist", "google", "gogole", "cat", "act", "tac", "dog"};
        Map<String, List<String>> groups = new TreeMap<>();
        for (String w : words) {
            char[] c = w.toCharArray();
            Arrays.sort(c);
            groups.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(w);
        }
        groups.values().forEach(System.out::println);
    }
}
