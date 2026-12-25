# Day 114 · Modern Java Features Tour (Java 8 to 21) and JShell

_Advanced Java_

## What changed in each LTS release
| Version | Highlights |
|---------|-----------|
| **8** (2014) | lambdas, streams, `Optional`, `java.time`, default methods |
| 9 | modules, JShell, `List.of`, private interface methods |
| 10 | `var` for local variables |
| **11** | `HttpClient`, `String.isBlank/strip/repeat/lines`, run `java File.java` directly |
| 14–16 | switch expressions, records, text blocks, `instanceof` patterns, `Stream.toList()` |
| **17** | sealed classes, strong JDK encapsulation |
| **21** | virtual threads, pattern matching for switch, record patterns, **sequenced collections** |
| 22+ | unnamed variables `_`, `Stream.gather`, implicit classes and instance `main` (preview → final in 25), FFM API |

## var
`var list = new ArrayList<String>();` — the type is inferred at compile time (still statically typed). Only for local variables with initialisers; use it when the type is obvious.

## Sequenced collections (21)
`List`, `Deque`, `LinkedHashSet`, `LinkedHashMap`, `TreeSet`… now share `getFirst()`, `getLast()`, `addFirst()`, `removeLast()`, `reversed()`.

## JShell
`jshell` is a REPL: type Java expressions and see results immediately — great for experiments (`/vars`, `/methods`, `/exit`).

## Examples

### Example 1: var, enhanced switch, records, text blocks and patterns together  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.Map;

public class Example1 {
    sealed interface Event permits Outage, Restored, Reading { }
    record Outage(String feeder, int minutes) implements Event { }
    record Restored(String feeder) implements Event { }
    record Reading(String meter, double kwh) implements Event { }

    static String describe(Event e) {
        return switch (e) {
            case Outage(var feeder, var min) when min > 60 -> "LONG outage on " + feeder + " (" + min + " min)";
            case Outage o -> "short outage on " + o.feeder();
            case Restored r -> r.feeder() + " restored";
            case Reading(var meter, var kwh) -> meter + " read " + kwh + " kWh";
        };
    }

    public static void main(String[] args) {
        var events = new ArrayList<Event>();                  // var: type inferred
        events.add(new Reading("EM-7", 12.5));
        events.add(new Outage("F-North", 95));
        events.add(new Outage("F-South", 12));
        events.add(new Restored("F-North"));
        for (var e : events) System.out.println(describe(e));

        var summary = """
                Report
                  events : %d
                  feeders: %s
                """.formatted(events.size(), Map.of("F-North", 2, "F-South", 1).keySet().stream().sorted().toList());
        System.out.print(summary);
        Object o = 42;
        if (o instanceof Integer i && i > 40) System.out.println("pattern matching instanceof: " + (i + 1));
    }
}
```

### Example 2: Sequenced collections and other Java 21 API additions  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedMap;
import java.util.TreeSet;

public class Example2 {
    public static void main(String[] args) {
        List<String> stops = new ArrayList<>(List.of("Kurukshetra", "Pipli", "Shahabad", "Ambala"));
        System.out.println("first " + stops.getFirst() + ", last " + stops.getLast() + ", reversed " + stops.reversed());
        stops.addFirst("Thanesar");
        stops.removeLast();
        System.out.println("after addFirst/removeLast: " + stops);

        LinkedHashSet<Integer> set = new LinkedHashSet<>(List.of(3, 1, 4, 1, 5));
        System.out.println("set first " + set.getFirst() + ", last " + set.getLast() + ", reversed " + set.reversed());

        SequencedMap<String, Double> readings = new LinkedHashMap<>();
        readings.put("08:00", 41.2);
        readings.put("12:00", 63.5);
        readings.put("18:00", 72.9);
        System.out.println("first entry " + readings.firstEntry() + ", last " + readings.lastEntry() + ", pollFirst " + readings.pollFirstEntry() + " -> " + readings);

        TreeSet<String> sorted = new TreeSet<>(List.of("delta", "alpha", "charlie"));
        System.out.println("TreeSet getFirst " + sorted.getFirst() + ", reversed " + sorted.reversed());
        System.out.println("String.indexOf(ch, from, to) (21): " + "a-b-c-d".indexOf('-', 2, 7) + ", StringBuilder.repeat (21): " + new StringBuilder().repeat("ab", 3));
        System.out.println("Character.isEmoji (21): " + Character.isEmoji(0x1F600) + ", Math.clamp (21): " + Math.clamp(275, 180, 260));
    }
}
```

### Example 3: Things JShell is great for, shown as a normal program  ([`Example3.java`](Example3.java))

```java
import java.util.stream.IntStream;

public class Example3 {
    public static void main(String[] args) {
        System.out.println("""
                Try these in jshell (type 'jshell' in a terminal):
                  jshell> 0.1 + 0.2
                  jshell> "Java".repeat(3)
                  jshell> var list = java.util.List.of(5, 2, 8)
                  jshell> list.stream().sorted().toList()
                  jshell> int sq(int x) { return x * x; }
                  jshell> sq(12)
                  jshell> /vars      /methods      /exit
                Results of those lines:""");
        System.out.println("  " + (0.1 + 0.2));
        System.out.println("  " + "Java".repeat(3));
        System.out.println("  " + java.util.List.of(5, 2, 8).stream().sorted().toList());
        System.out.println("  " + IntStream.of(12).map(x -> x * x).sum());
        System.out.println("Java 11+ can also run a single file directly: java Example3.java");
    }
}
```

## Practice

1. Rewrite an old Java 7-style program using records, var, switch expressions and streams.
2. Open JShell and test five String methods you learned.
3. Use `reversed()` on a LinkedHashMap to print entries newest first.
4. Read the JDK release notes of the newest Java version and list three new features.

---

[⬅ Day 113](../Day-113-Logging-Debugging-and-Writing-Clean-Java/README.md) · [🏠 Home](../README.md) · [Day 115 ➡](../Day-115-Interview-I-Predict-the-Output-Tricky-Questions/README.md)
