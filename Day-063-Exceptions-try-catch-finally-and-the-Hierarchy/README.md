# Day 063 · Exceptions: try, catch, finally and the Hierarchy

_Exception Handling_

## What is an exception?
An event that disrupts normal flow: dividing by zero, a missing file, a bad number format, a null reference. Java creates an **exception object** and **throws** it up the call stack until something **catches** it; if nothing does, the thread dies with a stack trace.

## Hierarchy
```
Throwable
├── Error                     (serious JVM problems: OutOfMemoryError, StackOverflowError — don't catch)
└── Exception
    ├── IOException, SQLException, ...      (CHECKED: must be caught or declared)
    └── RuntimeException                    (UNCHECKED: programming bugs)
        ├── ArithmeticException, NullPointerException, ArrayIndexOutOfBoundsException
        ├── IllegalArgumentException → NumberFormatException
        ├── IllegalStateException, ClassCastException, UnsupportedOperationException
```

## try / catch / finally
```java
try {
    risky();
} catch (NumberFormatException e) {        // most specific first
    ...
} catch (IllegalArgumentException | ArithmeticException e) {   // multi-catch (Java 7)
    ...
} finally {
    // ALWAYS runs (cleanup), even after return
}
```
Useful methods: `getMessage()`, `toString()`, `printStackTrace()`, `getCause()`, `getStackTrace()`.

## Examples

### Example 1: Catching common runtime exceptions  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        String[] inputs = {"42", "abc", "0", "-5", null};
        int[] slots = new int[3];
        for (String in : inputs) {
            try {
                int n = Integer.parseInt(in);          // may throw NumberFormatException
                int r = 100 / n;                        // may throw ArithmeticException
                slots[n] = r;                           // may throw ArrayIndexOutOfBoundsException
                System.out.println(in + " -> stored " + r);
            } catch (NumberFormatException e) {
                System.out.println(in + " -> not a number: " + e.getMessage());
            } catch (ArithmeticException e) {
                System.out.println(in + " -> arithmetic problem: " + e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println(in + " -> bad index: " + e.getMessage());
            }
        }
        System.out.println("program continues normally");
    }
}
```

### Example 2: finally always runs, even after return  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    static int test(int mode) {
        try {
            System.out.println("  try block, mode " + mode);
            if (mode == 1) return 10;
            if (mode == 2) throw new IllegalStateException("boom");
            return 20;
        } catch (IllegalStateException e) {
            System.out.println("  caught " + e.getMessage());
            return 30;
        } finally {
            System.out.println("  finally runs (cleanup)");
        }
    }

    public static void main(String[] args) {
        for (int m = 0; m <= 2; m++) System.out.println("returned " + test(m));
    }
}
```

### Example 3: The call stack, the stack trace and an uncaught exception  ([`Example3.java`](Example3.java))

```java
// Exit: 1
public class Example3 {
    static double average(int[] marks) {
        return (double) sum(marks) / marks.length;
    }

    static int sum(int[] marks) {
        int s = 0;
        for (int m : marks) s += m;
        return s;
    }

    public static void main(String[] args) {
        System.out.println("average = " + average(new int[] {70, 80, 90}));
        try {
            average(null);
        } catch (NullPointerException e) {
            System.out.println("caught: " + e.getClass().getSimpleName());
            for (StackTraceElement el : e.getStackTrace()) System.out.println("   at " + el.getMethodName() + " line " + el.getLineNumber());
        }
        System.out.println("now an UNCAUGHT exception ends the program with exit code 1:");
        System.out.println(average(new int[0]) > 0 ? "" : "NaN is not an exception: " + average(new int[0]));
        Object o = "text";
        Integer i = (Integer) o;                     // ClassCastException, not caught
        System.out.println(i);
    }
}
```

## Practice

1. Read numbers from an array of strings and sum only the valid ones, counting the invalid ones.
2. Show that `finally` runs even if the catch block throws a new exception.
3. Why should you not catch `Error`?
4. Which exceptions can `Integer.parseInt` throw? Check the documentation.

---

[⬅ Day 062](../Day-062-OOP-Practice-Day-A-Library-Management-Model/README.md) · [🏠 Home](../README.md) · [Day 064 ➡](../Day-064-Checked-vs-Unchecked-Exceptions-throw-and-throws/README.md)
