# Day 041 · Classic String Problems

_Strings_

## Interview favourites
| Problem | Idea |
|---------|------|
| Palindrome | two pointers from both ends (skip non-letters for sentences) |
| Anagram | sort both, or count letters with an `int[26]` |
| First non-repeating char | count, then scan again |
| Reverse words | split + reverse, or StringBuilder |
| Remove duplicates | `LinkedHashSet` or a boolean[] seen |
| Longest substring without repeats | sliding window |
| String compression | count runs: "aaabb" → "a3b2" |
| Rotation check | `(s1 + s1).contains(s2)` |
| Longest common prefix | compare column by column |
| Most frequent word | `HashMap<String, Integer>` |

## Examples

### Example 1: Palindromes, anagrams and rotation check  ([`Example1.java`](Example1.java))

```java
import java.util.Arrays;

public class Example1 {
    static boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            char a = s.charAt(i), b = s.charAt(j);
            if (!Character.isLetterOrDigit(a)) { i++; continue; }
            if (!Character.isLetterOrDigit(b)) { j--; continue; }
            if (Character.toLowerCase(a) != Character.toLowerCase(b)) return false;
            i++; j--;
        }
        return true;
    }

    static boolean anagram(String a, String b) {
        int[] count = new int[26];
        for (char c : a.toLowerCase().toCharArray()) if (Character.isLetter(c)) count[c - 'a']++;
        for (char c : b.toLowerCase().toCharArray()) if (Character.isLetter(c)) count[c - 'a']--;
        return Arrays.stream(count).allMatch(x -> x == 0);
    }

    public static void main(String[] args) {
        for (String s : new String[] {"Madam", "A man, a plan, a canal: Panama", "Java"})
            System.out.println("\"" + s + "\" palindrome? " + isPalindrome(s));
        System.out.println("listen/silent anagram? " + anagram("listen", "silent"));
        System.out.println("Dormitory/Dirty room anagram? " + anagram("Dormitory", "Dirty room"));
        String s1 = "ABCDE", s2 = "CDEAB";
        System.out.println(s2 + " is a rotation of " + s1 + "? " + (s1.length() == s2.length() && (s1 + s1).contains(s2)));
    }
}
```

### Example 2: First non-repeating character, compression and longest common prefix  ([`Example2.java`](Example2.java))

```java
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
```

### Example 3: Sliding window: longest substring without repeating characters  ([`Example3.java`](Example3.java))

```java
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
```

## Practice

1. Find the most frequent character and the most frequent word in a paragraph.
2. Check whether two strings are isomorphic ("egg" and "add").
3. Find all permutations of a string that are palindromes.
4. Remove adjacent duplicates repeatedly ("abbaca" → "ca").

---

[⬅ Day 040](../Day-040-The-Character-Class-and-Unicode/README.md) · [🏠 Home](../README.md) · [Day 042 ➡](../Day-042-Regular-Expressions/README.md)
