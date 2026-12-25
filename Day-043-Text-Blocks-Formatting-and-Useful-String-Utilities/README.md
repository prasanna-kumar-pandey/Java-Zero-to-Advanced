# Day 043 · Text Blocks, Formatting and Useful String Utilities

_Strings_

## Text blocks (Java 15)
```java
String json = """
        {
          "name": "Prasanna",
          "branch": "EE"
        }
        """;
```
- Start with `"""` and a newline; the common indentation is removed automatically.
- `\` at the end of a line joins lines; `\s` keeps a trailing space.
- Perfect for JSON, SQL, HTML and multi-line messages.

## Formatting
- `String.format("%-10s|%8.2f", name, value)` and `"...".formatted(...)`.
- `%,d` thousands separators, `%05d` zero padding, `%e` scientific, `%x` hex, `%b` boolean, `%n` newline, `%%` percent.

## Handy utilities
- `String.join`, `StringJoiner(", ", "[", "]")` — joining with prefix/suffix.
- `Collectors.joining` (streams).
- `String.valueOf(char[])`, `new String(bytes, StandardCharsets.UTF_8)`, `s.getBytes(UTF_8)` — encoding.
- `Objects.requireNonNullElse(s, "default")`.

## Examples

### Example 1: Text blocks for JSON, SQL and HTML  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        String name = "Prasanna Kumar Pandey";
        String json = """
                {
                  "name": "%s",
                  "institute": "NIT Kurukshetra",
                  "skills": ["Java", "Python", "MATLAB"]
                }
                """.formatted(name);
        System.out.print(json);

        String sql = """
                SELECT feeder, SUM(kwh) AS energy
                FROM meter_readings
                WHERE reading_date >= '2026-11-01'
                GROUP BY feeder
                ORDER BY energy DESC;
                """;
        System.out.print(sql);

        String oneLine = """
                This text block is \
                joined into one line.\s
                """;
        System.out.println("[" + oneLine.strip() + "] lines in sql: " + sql.lines().count());
    }
}
```

### Example 2: Format specifiers in one place  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        System.out.println(String.format("[%10s] [%-10s] [%.3s]", "right", "left", "truncate"));
        System.out.println(String.format("[%5d] [%-5d] [%05d] [%,d] [%+d]", 42, 42, 42, 12345678, 42));
        System.out.println(String.format("[%.2f] [%10.3f] [%e] [%.2e]", Math.PI, Math.E, 6.02214076e23, 0.000123));
        System.out.println(String.format("[%x] [%X] [%o] [%08X]", 255, 255, 8, 48879));
        System.out.println(String.format("[%b] [%c] [%%] [%s]", true, 'J', java.time.LocalDate.of(2026, 11, 26)));
        System.out.println(String.format("%2$s before %1$s", "first", "second"));
    }
}
```

### Example 3: StringJoiner, encodings and null-safe defaults  ([`Example3.java`](Example3.java))

```java
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.StringJoiner;

public class Example3 {
    public static void main(String[] args) {
        StringJoiner sj = new StringJoiner(", ", "{", "}");
        sj.setEmptyValue("EMPTY");
        System.out.println("empty joiner: " + sj);
        for (String s : new String[] {"solar", "wind", "hydro"}) sj.add(s);
        System.out.println("joiner: " + sj);

        String text = "नमस्ते Java";
        byte[] utf8 = text.getBytes(StandardCharsets.UTF_8);
        System.out.println(text.length() + " chars -> " + utf8.length + " bytes in UTF-8");
        System.out.println("decoded back: " + new String(utf8, StandardCharsets.UTF_8));

        String nickname = null;
        System.out.println("hello, " + Objects.requireNonNullElse(nickname, "guest"));
        System.out.println("toString of null: " + Objects.toString(nickname, "n/a"));
    }
}
```

## Practice

1. Write an HTML email template as a text block and fill it with `formatted`.
2. Print a receipt with right-aligned prices using `%10.2f`.
3. Build "[a | b | c]" with StringJoiner.
4. What happens to the indentation of a text block if the closing `"""` is moved to the left?

---

[⬅ Day 042](../Day-042-Regular-Expressions/README.md) · [🏠 Home](../README.md) · [Day 044 ➡](../Day-044-Classes-and-Objects/README.md)
