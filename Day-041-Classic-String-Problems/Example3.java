// Day 041 · Classic String Problems
// Sliding window: longest substring without repeating characters
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.HashMap;
import java.util.Map;

public class Example3 {
    static String longestUnique(String s) {
        Map<Character, Integer> last = new HashMap<>();
        int start = 0, bestStart = 0, bestLen = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (last.containsKey(c) && last.get(c) >= start) start = last.get(c) + 1;   // shrink the window
            last.put(c, i);
            if (i - start + 1 > bestLen) { bestLen = i - start + 1; bestStart = start; }
        }
        return s.substring(bestStart, bestStart + bestLen);
    }

    public static void main(String[] args) {
        for (String s : new String[] {"abcabcbb", "bbbbb", "pwwkew", "kurukshetra", ""})
            System.out.println("\"" + s + "\" -> \"" + longestUnique(s) + "\"");

        String sentence = "Java  is   a   popular   language";
        String[] words = sentence.trim().split("\\s+");
        StringBuilder rev = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) rev.append(words[i]).append(i > 0 ? " " : "");
        System.out.println("reversed words: " + rev);
    }
}
