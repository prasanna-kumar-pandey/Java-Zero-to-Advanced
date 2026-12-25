# Day 036 · Command-Line Arguments

_Arrays_

## String[] args
Arguments typed after the class name arrive in `args`:
```
java Calc 12 + 5      ->  args = {"12", "+", "5"},  args.length = 3
java Main.java a b    ->  (single-file launch) args = {"a", "b"}
```
- Unlike C, `args[0]` is the **first argument**, not the program name.
- They are always Strings: convert with `Integer.parseInt`, `Double.parseDouble`.
- Quote arguments with spaces: `java Greet "Prasanna Pandey"`.
- In IntelliJ: *Run → Edit Configurations → Program arguments*.

## Good practice
Check `args.length`, print a **usage** message, and exit with a non-zero code on errors: `System.exit(1)`.

## Examples

### Example 1: Printing and converting command-line arguments  ([`Example1.java`](Example1.java))

```java
// Args: 230 0.92 "power meter" 15
public class Example1 {
    public static void main(String[] args) {
        System.out.println("number of arguments: " + args.length);
        for (int i = 0; i < args.length; i++) System.out.println("args[" + i + "] = " + args[i]);
        if (args.length >= 2) {
            double volts = Double.parseDouble(args[0]);
            double pf = Double.parseDouble(args[1]);
            System.out.printf("power at 10 A = %.1f W%n", volts * 10 * pf);
        }
    }
}
```

### Example 2: A command-line calculator with usage and exit codes  ([`Example2.java`](Example2.java))

```java
// Args: 12.5 x 4
public class Example2 {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.err.println("usage: java Example2 <number> <+|-|x|/> <number>");
            System.exit(1);
        }
        double a, b;
        try {
            a = Double.parseDouble(args[0]);
            b = Double.parseDouble(args[2]);
        } catch (NumberFormatException e) {
            System.err.println("not a number: " + e.getMessage());
            System.exit(2);
            return;
        }
        double r = switch (args[1]) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "x", "*" -> a * b;
            case "/" -> b == 0 ? Double.NaN : a / b;
            default -> { System.err.println("unknown operator " + args[1]); System.exit(3); yield 0; }
        };
        System.out.println(a + " " + args[1] + " " + b + " = " + r);
    }
}
```

### Example 3: Options and flags: a small word statistics tool  ([`Example3.java`](Example3.java))

```java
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
```

## Practice

1. Print the sum of all numbers given as arguments, ignoring invalid ones.
2. Write `java Rect 4 6` that prints the area and perimeter, with a usage message when arguments are missing.
3. Write a program that prints its arguments sorted alphabetically.
4. Pass arguments to a program from IntelliJ and from the terminal.

---

[⬅ Day 035](../Day-035-Classic-Array-Problems/README.md) · [🏠 Home](../README.md) · [Day 037 ➡](../Day-037-Strings-Creation-Immutability-and-the-String-Pool/README.md)
