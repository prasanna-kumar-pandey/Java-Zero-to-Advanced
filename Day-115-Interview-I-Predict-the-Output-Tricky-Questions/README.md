# Day 115 · Interview I: Predict the Output (Tricky Questions)

_Interview Preparation_

## How to approach output questions
1. Check **types** first (int division, char arithmetic, overflow, autoboxing).
2. Remember **evaluation order**: left to right, `+` with Strings becomes concatenation from that point on.
3. Know the **special cases**: Integer cache (−128…127), string pool, `finally` overriding returns, static vs dynamic binding, field hiding, `==` vs `equals`.
4. Then trace line by line.

Each example prints the question, the answer and a one-line reason. Try to answer before running!

## Examples

### Example 1: Strings, operators and type promotion  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static void q(int n, String question, Object answer, String why) {
        System.out.printf("Q%d. %-38s -> %-14s %s%n", n, question, answer, why);
    }

    public static void main(String[] args) {
        q(1, "1 + 2 + \"3\" + 4 + 5", 1 + 2 + "3" + 4 + 5, "left to right: 3, then string");
        q(2, "'a' + 'b' + \"c\"", 'a' + 'b' + "c", "chars add as ints first (97+98)");
        q(3, "\"\" + 'a' + 'b'", "" + 'a' + 'b', "string first -> concatenation");
        q(4, "7 / 2 * 2.0", 7 / 2 * 2.0, "int division first: 3 * 2.0");
        q(5, "(int) 'A' + 1", (int) 'A' + 1, "char code of A is 65");
        q(6, "Integer.MAX_VALUE + 1", Integer.MAX_VALUE + 1, "overflow wraps around");
        q(7, "0.1 + 0.2 == 0.3", 0.1 + 0.2 == 0.3, "binary floating point");
        q(8, "10 % -3 and -10 % 3", (10 % -3) + " and " + (-10 % 3), "sign follows the dividend");
        q(9, "(byte) 200", (byte) 200, "200 - 256");
        q(10, "1.0 / 0 and 0.0 / 0", (1.0 / 0) + " " + (0.0 / 0), "no exception for doubles");
        q(11, "Math.round(-2.5) and Math.round(2.5)", Math.round(-2.5) + " " + Math.round(2.5), "rounds half up (toward +inf)");
        q(12, "\"Java\".substring(1, 3)", "Java".substring(1, 3), "end index excluded");
        int x = 5;
        x = x++ + ++x;
        q(13, "x = 5; x = x++ + ++x", x, "5 + 7");
        q(14, "true ^ true || false", true ^ true || false, "XOR binds tighter than ||");
    }
}
```

### Example 2: Objects, wrappers, static and finally traps  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    static class Parent { String name = "parent"; static String kind() { return "Parent.kind"; } String who() { return "Parent.who"; } }
    static class Child extends Parent { String name = "child"; static String kind() { return "Child.kind"; } @Override String who() { return "Child.who"; } }

    @SuppressWarnings("finally")
    static int tricky() {
        try { return 1; } finally { return 2; }            // finally overrides the return
    }

    static void q(int n, String question, Object answer, String why) {
        System.out.printf("Q%d. %-40s -> %-14s %s%n", n, question, answer, why);
    }

    public static void main(String[] args) {
        Integer a = 127, b = 127, c = 1000, d = 1000;
        q(1, "Integer 127 == 127", a == b, "cached");
        q(2, "Integer 1000 == 1000", c == d, "different objects");
        String s1 = "hi", s2 = "h" + "i", s3 = new String("hi");
        q(3, "\"hi\" == \"h\" + \"i\"", s1 == s2, "constant folded at compile time");
        q(4, "\"hi\" == new String(\"hi\")", s1 == s3, "new object");
        Parent p = new Child();
        q(5, "Parent p = new Child(); p.name", p.name, "fields are not polymorphic");
        q(6, "p.who()", p.who(), "methods are (dynamic dispatch)");
        q(7, "Parent.kind() vs Child.kind()", Parent.kind() + "/" + Child.kind(), "static methods are hidden");
        q(8, "try { return 1 } finally { return 2 }", tricky(), "finally wins");
        List<Integer> list = new ArrayList<>(List.of(10, 20, 30));
        list.remove(1);
        q(9, "list[10,20,30].remove(1)", list, "removes the INDEX 1");
        char[] chars = {'a', 'b'};
        q(10, "String.valueOf(char[]) vs Object", String.valueOf(chars) + " / " + (chars.toString().startsWith("[C@") ? "[C@..." : "?"), "toString of arrays");
        StringBuilder sb1 = new StringBuilder("x"), sb2 = new StringBuilder("x");
        q(11, "sb1.equals(sb2)", sb1.equals(sb2), "StringBuilder has no equals override");
        q(12, "null instanceof Object", null instanceof Object, "instanceof is false for null");
    }
}
```

### Example 3: Loops, switch, recursion and exceptions puzzles  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    static int count = 0;
    static int f(int n) { count++; return n <= 1 ? n : f(n - 1) + f(n - 2); }

    @SuppressWarnings("fallthrough")
    static String grade(int g) {
        String r = "";
        switch (g) {
            case 1: r += "A";
            case 2: r += "B";
            case 3: r += "C"; break;
            default: r += "D";
        }
        return r;
    }

    static String exceptions() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("try ");
            throw new IllegalStateException();
        } catch (RuntimeException e) {
            sb.append("catch ");
        } finally {
            sb.append("finally ");
        }
        return sb.append("after").toString();
    }

    public static void main(String[] args) {
        int i = 0;
        for (; i < 10; i += 3) { }
        System.out.println("Q1. for (i = 0; i < 10; i += 3) {} -> i = " + i + "   (0, 3, 6, 9, 12 stops)");

        int loops = 0;
        for (byte b = 120; b > 0 && loops < 1000; b++) loops++;
        System.out.println("Q2. byte b from 120 while b > 0, b++ -> " + loops + " loops   (overflows to -128 after 127)");

        System.out.println("Q3. switch fall-through grade(1) = " + grade(1) + ", grade(2) = " + grade(2) + ", grade(9) = " + grade(9));
        System.out.println("Q4. calls made by naive fib(10) = " + (f(10) == 55 ? count : -1) + "   (exponential)");
        System.out.println("Q5. try/catch/finally order: " + exceptions());

        String s = null;
        System.out.println("Q6. null + \"x\" = " + (s + "x") + "   (null becomes \"null\" in concatenation)");
        int[] arr = new int[3];
        System.out.println("Q7. default int array element = " + arr[1] + ", default String array element = " + (new String[1])[0]);
        long big = 1_000_000 * 1_000_000;
        long right = 1_000_000L * 1_000_000;
        System.out.println("Q8. 1_000_000 * 1_000_000 as int math = " + big + ", with L = " + right);
    }
}
```

## Practice

1. Predict: `System.out.println(1 + 2 + "" + 1 + 2);`
2. Predict: `char c = 'A'; c += 1; System.out.println(c);` and explain why `c = c + 1` does not compile.
3. Predict the output when a static method and an instance method have the same name in parent and child.
4. Collect 10 more tricky output questions from mock tests and verify them by running.

---

[⬅ Day 114](../Day-114-Modern-Java-Features-Tour-Java-8-to-21-and-JShell/README.md) · [🏠 Home](../README.md) · [Day 116 ➡](../Day-116-Interview-II-Core-Java-Theory-Questions/README.md)
