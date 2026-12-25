# Day 042 · Regular Expressions

_Strings_

## Regex basics
| Pattern | Meaning |
|---------|---------|
| `.` | any character |
| `\d` `\w` `\s` | digit, word char [A-Za-z0-9_], whitespace (upper case = NOT) |
| `[abc]` `[^abc]` `[a-z]` | character classes |
| `*` `+` `?` `{n}` `{n,m}` | repetition: 0+, 1+, 0/1, exactly n, n to m |
| `^` `$` | start, end |
| `(...)` `(?<name>...)` | group, named group |
| `a\|b` | alternation |
| `\b` | word boundary |

In Java strings the backslash itself must be escaped: `"\\d+"`.

## Using regex
```java
s.matches("\\d{6}")                         // whole string
s.replaceAll("\\s+", " ")
s.split("[,;]")
Pattern p = Pattern.compile("(\\w+)@(\\w+)\\.com");   // compile once, reuse
Matcher m = p.matcher(text);
while (m.find()) { m.group(1); m.start(); }
```
Flags: `Pattern.CASE_INSENSITIVE`, or inline `(?i)`.

## Examples

### Example 1: Validating input with matches  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        String mobile = "[6-9]\\d{9}";
        String pincode = "[1-9]\\d{5}";
        String email = "[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+";
        String vehicle = "[A-Z]{2}\\s?\\d{2}\\s?[A-Z]{1,2}\\s?\\d{4}";
        String strong = "(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[^\\w\\s]).{8,}";    // look-aheads

        String[][] tests = {
            {"mobile", mobile, "9876543210"}, {"mobile", mobile, "1234567890"},
            {"pincode", pincode, "136119"}, {"pincode", pincode, "036119"},
            {"email", email, "student.ee@nitkkr.ac.in"}, {"email", email, "bad@com"},
            {"vehicle", vehicle, "HR 07 AB 1234"}, {"vehicle", vehicle, "HR07X12"},
            {"password", strong, "Grid@2026"}, {"password", strong, "grid2026"},
        };
        for (String[] t : tests) System.out.printf("%-9s %-26s %s%n", t[0], t[2], t[2].matches(t[1]) ? "valid" : "INVALID");
    }
}
```

### Example 2: Pattern and Matcher: extracting data with groups  ([`Example2.java`](Example2.java))

```java
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Example2 {
    public static void main(String[] args) {
        String log = """
                2026-11-20 10:15:02 METER-07 V=231.4 I=12.80 status=OK
                2026-11-20 10:15:07 METER-12 V=219.9 I=31.05 status=LOW_VOLTAGE
                2026-11-20 10:15:12 METER-07 V=246.2 I=11.10 status=HIGH_VOLTAGE
                """;
        Pattern p = Pattern.compile("(?<time>\\d{2}:\\d{2}:\\d{2}) (?<meter>METER-\\d+) V=(?<v>[\\d.]+) I=(?<i>[\\d.]+) status=(?<status>\\w+)");
        Matcher m = p.matcher(log);
        while (m.find()) {
            double power = Double.parseDouble(m.group("v")) * Double.parseDouble(m.group("i"));
            System.out.printf("%s %-9s %7.1f W  %s%n", m.group("time"), m.group("meter"), power, m.group("status"));
        }

        Matcher words = Pattern.compile("\\b[Vv]\\w*").matcher("Voltage varies, but the value is valid");
        StringBuilder found = new StringBuilder();
        while (words.find()) found.append(words.group()).append("@").append(words.start()).append(' ');
        System.out.println("words starting with v: " + found);
    }
}
```

### Example 3: replaceAll with groups, split and case-insensitive matching  ([`Example3.java`](Example3.java))

```java
import java.util.Arrays;
import java.util.regex.Pattern;

public class Example3 {
    public static void main(String[] args) {
        String date = "26/11/2026";
        System.out.println("dd/mm/yyyy -> yyyy-mm-dd: " + date.replaceAll("(\\d{2})/(\\d{2})/(\\d{4})", "$3-$2-$1"));
        System.out.println("collapse spaces: [" + "too    many     spaces".replaceAll("\\s+", " ") + "]");
        System.out.println("mask card: " + "4111222233334444".replaceAll("\\d(?=\\d{4})", "*"));
        System.out.println("split on , ; or |: " + Arrays.toString("a,b;c|d , e".split("\\s*[,;|]\\s*")));
        System.out.println("camelCase -> snake_case: " + "totalHarmonicDistortion".replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase());

        Pattern java = Pattern.compile("java", Pattern.CASE_INSENSITIVE);
        System.out.println("JAVA found: " + java.matcher("I love JAVA").find() + ", inline flag: " + "JaVa".matches("(?i)java"));
        System.out.println("count of digits: " + "R2D2 and C3PO".replaceAll("\\D", "").length());
    }
}
```

## Practice

1. Validate an IFSC code (4 letters, 0, 6 alphanumerics).
2. Extract all hashtags from a tweet.
3. Find all numbers (including decimals) in a sentence and add them up.
4. Replace every date in "YYYY-MM-DD" form with "DD Mon YYYY".

---

[⬅ Day 041](../Day-041-Classic-String-Problems/README.md) · [🏠 Home](../README.md) · [Day 043 ➡](../Day-043-Text-Blocks-Formatting-and-Useful-String-Utilities/README.md)
