# Day 019 · The switch Statement and Switch Expressions

_Control Flow_

## Classic switch (statement)
```java
switch (day) {
    case 1: System.out.println("Mon"); break;
    case 6:
    case 7: System.out.println("Weekend"); break;
    default: System.out.println("Weekday");
}
```
- Works with `int`, `char`, `byte`, `short`, their wrappers, **`String`** (Java 7) and **`enum`**.
- Without `break`, execution **falls through** to the next case.

## Arrow-style switch (Java 14)
```java
switch (day) {
    case 6, 7 -> System.out.println("Weekend");   // several labels, no fall-through, no break
    default   -> System.out.println("Weekday");
}
```

## Switch expressions return a value (Java 14)
```java
String type = switch (day) {
    case 6, 7 -> "Weekend";
    case 1, 2, 3, 4, 5 -> "Weekday";
    default -> throw new IllegalArgumentException("bad day " + day);
};
int bonus = switch (grade) {
    case 'A' -> 5000;
    case 'B' -> { int base = 3000; yield base + 500; }   // a block returns its value with yield
    default -> 0;
};
```
A switch expression must be **exhaustive** (cover every possible value, usually with `default`).

## Pattern matching for switch (Java 21)
```java
String describe(Object o) {
    return switch (o) {
        case null -> "null!";
        case Integer i when i > 100 -> "big int " + i;     // guard with when
        case Integer i -> "int " + i;
        case String s -> "string of length " + s.length();
        default -> "something else";
    };
}
```

## Examples

### Example 1: Classic switch with Strings and fall-through  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        String[] commands = {"start", "STOP", "pause", "reset", "jump"};
        for (String cmd : commands) {
            switch (cmd.toLowerCase()) {
                case "start":
                    System.out.println(cmd + ": motor running");
                    break;
                case "stop":
                case "pause":                                   // two labels share code
                    System.out.println(cmd + ": motor halted");
                    break;
                case "reset":
                    System.out.println(cmd + ": counters cleared");
                    // fall through on purpose
                case "init":
                    System.out.println(cmd + ": controller initialised");
                    break;
                default:
                    System.out.println(cmd + ": unknown command");
            }
        }
    }
}
// WARNING EXPECTED: javac -Xlint warns "possible fall-through into case" for the reset case.
```

### Example 2: Arrow-style switch and switch expressions with yield  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    static int daysIn(int month, int year) {
        return switch (month) {
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
                yield leap ? 29 : 28;
            }
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            default -> throw new IllegalArgumentException("invalid month " + month);
        };
    }

    public static void main(String[] args) {
        for (int m = 1; m <= 12; m++) System.out.print(daysIn(m, 2024) + " ");
        System.out.println("(2024)");

        char op = '*';
        double a = 12, b = 4;
        double result = switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*', 'x' -> a * b;
            case '/' -> a / b;
            default -> Double.NaN;
        };
        System.out.println(a + " " + op + " " + b + " = " + result);
    }
}
```

### Example 3: Pattern matching for switch with guards (Java 21)  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    static String describe(Object o) {
        return switch (o) {
            case null -> "null value";
            case Integer i when i < 0 -> "negative integer " + i;
            case Integer i -> "integer " + i + (i % 2 == 0 ? " (even)" : " (odd)");
            case Double d -> String.format("double %.2f", d);
            case String s when s.isBlank() -> "blank string";
            case String s -> "string \"" + s + "\" with " + s.length() + " chars";
            case int[] arr -> "int array of length " + arr.length;
            default -> "some " + o.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        Object[] things = {42, -7, 3.14159, "Kurukshetra", "  ", new int[] {1, 2, 3}, 'Z', null};
        for (Object t : things) System.out.println(describe(t));
    }
}
```

## Practice

1. Write a menu with a switch expression that returns the area of a circle, square or triangle.
2. Convert a grade letter to grade points with an arrow-style switch.
3. Use pattern matching for switch to sum a list of mixed Integers, Doubles and numeric Strings.
4. What happens if a switch expression on an `int` has no `default`? Try it.

---

[⬅ Day 018](../Day-018-Decisions-with-if-else-if-and-Nested-if/README.md) · [🏠 Home](../README.md) · [Day 020 ➡](../Day-020-Loops-while-and-do-while/README.md)
