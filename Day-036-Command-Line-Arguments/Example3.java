// Day 036 · Command-Line Arguments
// Options and flags: a small word statistics tool
// Run: java Example3.java        (or: javac Example3.java && java Example3)
// Args: -u -n 3 "java is fun and java is fast and java is everywhere"
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

public class Example3 {
    public static void main(String[] args) {
        boolean upper = false;
        int top = 5;
        String text = null;
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-u" -> upper = true;
                case "-n" -> top = Integer.parseInt(args[++i]);
                default -> text = args[i];
            }
        }
        if (text == null) { System.err.println("usage: java Example3 [-u] [-n N] \"text\""); return; }
        Map<String, Integer> counts = new TreeMap<>();
        for (String w : text.split("\\s+")) counts.merge(upper ? w.toUpperCase() : w, 1, Integer::sum);
        String[] words = counts.keySet().toArray(new String[0]);
        Arrays.sort(words, (x, y) -> counts.get(y) - counts.get(x));
        for (int i = 0; i < Math.min(top, words.length); i++) System.out.println(words[i] + " " + counts.get(words[i]));
    }
}
