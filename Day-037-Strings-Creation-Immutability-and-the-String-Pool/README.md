# Day 037 · Strings: Creation, Immutability and the String Pool

_Strings_

## String is an object
```java
String a = "Java";                 // literal -> stored in the String Pool
String b = "Java";                 // same pooled object as a
String c = new String("Java");     // a NEW object on the heap
```
- `a == b` → true (same object), `a == c` → false, `a.equals(c)` → true.
- **Always compare contents with `equals`** (or `equalsIgnoreCase`), never `==`.
- `c.intern()` returns the pooled copy.

## Immutability
A String can never change. Methods like `toUpperCase`, `replace`, `concat` return a **new** String:
```java
String s = "hello";
s.toUpperCase();          // result thrown away, s is still "hello"
s = s.toUpperCase();      // now s refers to the new String
```
Why immutable? Safe to share (pool), thread-safe, safe as `HashMap` keys (hash cached), security (file names, URLs can't be changed after checks).

## Concatenation
`+` creates new Strings. In a loop that is slow (O(n²) copying) → use `StringBuilder`. The compiler optimises single expressions like `"a" + x + "b"` itself.

## Strings and memory
Since Java 9 strings are stored compactly (one byte per character for Latin-1 text, **compact strings**).

## Examples

### Example 1: == vs equals and the String Pool  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        String a = "Kurukshetra";
        String b = "Kurukshetra";
        String c = new String("Kurukshetra");
        String d = c.intern();
        String e = "Kuru" + "kshetra";                 // compile-time constant -> pooled
        String part = "Kuru";
        String f = part + "kshetra";                   // built at run time -> new object

        System.out.println("a == b       : " + (a == b));
        System.out.println("a == c       : " + (a == c));
        System.out.println("a.equals(c)  : " + a.equals(c));
        System.out.println("a == d       : " + (a == d) + "  (intern returns the pooled copy)");
        System.out.println("a == e       : " + (a == e));
        System.out.println("a == f       : " + (a == f) + ", a.equals(f): " + a.equals(f));
        System.out.println("equalsIgnoreCase: " + "JAVA".equalsIgnoreCase("java"));
    }
}
```

### Example 2: Immutability: methods return new strings  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        String s = "power system";
        s.toUpperCase();
        s.replace("power", "control");
        System.out.println("after calls without assignment: " + s);

        String upper = s.toUpperCase();
        String replaced = s.replace("power", "control");
        System.out.println("upper    : " + upper);
        System.out.println("replaced : " + replaced);
        System.out.println("original : " + s);

        String t = s;
        s = s + " analysis";                        // s now refers to a new object
        System.out.println("t = " + t + " | s = " + s);
    }
}
```

### Example 3: String concatenation in a loop vs StringBuilder  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        int n = 30_000;
        long t0 = System.nanoTime();
        String s = "";
        for (int i = 0; i < n; i++) s += i % 10;          // creates a new String every time
        long t1 = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(i % 10);    // grows one buffer
        String s2 = sb.toString();
        long t2 = System.nanoTime();
        System.out.println("same result: " + s.equals(s2) + ", length " + s2.length());
        System.out.println("StringBuilder was faster: " + ((t2 - t1) < (t1 - t0)));
    }
}
```

## Practice

1. Predict the output of `"a" + 1 + 2`, `1 + 2 + "a"` and `"a" + (1 + 2)`.
2. Why should passwords be kept in a `char[]` instead of a String?
3. Write a method that compares two strings safely when either may be null.
4. Explain why `s.concat("x")` alone does not change `s`.

---

[⬅ Day 036](../Day-036-Command-Line-Arguments/README.md) · [🏠 Home](../README.md) · [Day 038 ➡](../Day-038-Important-String-Methods/README.md)
