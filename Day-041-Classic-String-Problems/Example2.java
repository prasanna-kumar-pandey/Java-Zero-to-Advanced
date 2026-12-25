// Day 041 · Classic String Problems
// First non-repeating character, compression and longest common prefix
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.LinkedHashMap;
import java.util.Map;

public class Example2 {
    static String compress(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); ) {
            int j = i;
            while (j < s.length() && s.charAt(j) == s.charAt(i)) j++;
            sb.append(s.charAt(i)).append(j - i);
            i = j;
        }
        return sb.length() < s.length() ? sb.toString() : s;
    }

    static String commonPrefix(String... words) {
        for (int i = 0; i < words[0].length(); i++)
            for (String w : words)
                if (i >= w.length() || w.charAt(i) != words[0].charAt(i)) return words[0].substring(0, i);
        return words[0];
    }

    public static void main(String[] args) {
        String s = "swiss cheese";
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char c : s.toCharArray()) counts.merge(c, 1, Integer::sum);
        for (var e : counts.entrySet())
            if (e.getValue() == 1) { System.out.println("first non-repeating in \"" + s + "\": '" + e.getKey() + "'"); break; }

        System.out.println("compress aaabbbbcdd -> " + compress("aaabbbbcdd") + ", abc -> " + compress("abc"));
        System.out.println("common prefix: " + commonPrefix("transformer", "transmission", "transistor", "transit"));
    }
}
