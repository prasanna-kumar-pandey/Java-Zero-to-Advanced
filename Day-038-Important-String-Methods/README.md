# Day 038 · Important String Methods

_Strings_

## Inspecting
| Method | Result |
|--------|--------|
| `length()`, `isEmpty()`, `isBlank()` (11) | size, empty, only whitespace |
| `charAt(i)` | char at index |
| `indexOf(x)`, `indexOf(x, from)`, `lastIndexOf(x)` | position or −1 |
| `contains`, `startsWith`, `endsWith` | boolean tests |
| `equals`, `equalsIgnoreCase`, `compareTo`, `compareToIgnoreCase` | comparison (compareTo: <0, 0, >0, dictionary order) |
| `matches(regex)` | whole string matches a regex |

## Creating new strings
| Method | Result |
|--------|--------|
| `substring(begin)`, `substring(begin, end)` | part (end exclusive) |
| `toUpperCase()`, `toLowerCase()` | case |
| `trim()`, `strip()` (11), `stripLeading/Trailing` | remove spaces (strip is Unicode aware) |
| `replace(a, b)`, `replaceAll(regex, b)`, `replaceFirst` | replacement |
| `concat`, `repeat(n)` (11) | joining, repetition |
| `String.join(sep, parts...)`, `String.valueOf(x)` | join, convert |
| `split(regex)`, `split(regex, limit)` | String[] |
| `toCharArray()`, `chars()` | char[] / IntStream |
| `lines()`, `indent(n)` (11/12) | stream of lines, indentation |
| `formatted(args)` (15), `String.format` | formatting |

## Examples

### Example 1: Searching inside strings  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        String s = "the transformer steps the voltage up and the current down";
        System.out.println("length          : " + s.length());
        System.out.println("charAt(4)       : " + s.charAt(4));
        System.out.println("indexOf(\"the\")  : " + s.indexOf("the"));
        System.out.println("indexOf(\"the\",1): " + s.indexOf("the", 1));
        System.out.println("lastIndexOf(the): " + s.lastIndexOf("the"));
        System.out.println("contains volt   : " + s.contains("volt"));
        System.out.println("startsWith the  : " + s.startsWith("the") + ", endsWith down: " + s.endsWith("down"));

        int count = 0;
        for (int i = s.indexOf("the"); i >= 0; i = s.indexOf("the", i + 1)) count++;
        System.out.println("\"the\" occurs " + count + " times");

        System.out.println("\"apple\".compareTo(\"banana\") = " + "apple".compareTo("banana"));
        System.out.println("\"Zebra\".compareToIgnoreCase(\"apple\") = " + "Zebra".compareToIgnoreCase("apple"));
        System.out.println("isBlank on \"   \": " + "   ".isBlank() + ", isEmpty: " + "   ".isEmpty());
    }
}
```

### Example 2: Transforming: substring, replace, trim, split, join  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        String email = "  Prasanna.Pandey@Example.COM  ";
        String clean = email.strip().toLowerCase();
        String user = clean.substring(0, clean.indexOf('@'));
        String domain = clean.substring(clean.indexOf('@') + 1);
        System.out.println("clean = [" + clean + "], user = " + user + ", domain = " + domain);

        String csv = "R-phase,231.5,  Y-phase ,229.8,B-phase,  232.1";
        String[] parts = csv.split("\\s*,\\s*");
        for (int i = 0; i < parts.length; i += 2) System.out.println(parts[i].trim() + " -> " + Double.parseDouble(parts[i + 1]) + " V");

        System.out.println(String.join(" | ", "Generation", "Transmission", "Distribution"));
        System.out.println("2026-11-26".replace('-', '/') + "  " + "a1b22c333".replaceAll("[0-9]+", "#"));
        System.out.println("split with limit: " + java.util.Arrays.toString("a:b:c:d".split(":", 2)));
        System.out.println("=".repeat(20));
    }
}
```

### Example 3: Lines, indent, chars and valueOf  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        String report = "line one\nline two\n\nline four";
        System.out.println("number of lines: " + report.lines().count());
        report.lines().filter(l -> !l.isBlank()).map(String::toUpperCase).forEach(System.out::println);
        System.out.print("indented:\n" + "alpha\nbeta\n".indent(4));

        String word = "Electrical";
        long vowels = word.toLowerCase().chars().filter(ch -> "aeiou".indexOf(ch) >= 0).count();
        System.out.println(word + " has " + vowels + " vowels");
        char[] letters = word.toCharArray();
        java.util.Arrays.sort(letters);
        System.out.println("sorted letters: " + new String(letters));

        String fromNumbers = String.valueOf(3.14) + String.valueOf(true) + String.valueOf(42) + String.valueOf(new char[] {'o', 'k'});
        System.out.println(fromNumbers);
        System.out.println("%s scored %d (%.1f%%)".formatted("Charu", 456, 91.2));
    }
}
```

## Practice

1. Extract the file extension from "report.final.pdf".
2. Count the words in a sentence, ignoring extra spaces.
3. Capitalise the first letter of every word.
4. Check if a string is a valid Indian mobile number (10 digits starting with 6–9) without regex.

---

[⬅ Day 037](../Day-037-Strings-Creation-Immutability-and-the-String-Pool/README.md) · [🏠 Home](../README.md) · [Day 039 ➡](../Day-039-StringBuilder-and-StringBuffer/README.md)
