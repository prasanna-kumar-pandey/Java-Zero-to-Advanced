# Day 029 · Recursion

_Methods_

## A method that calls itself
Every recursive method needs:
1. a **base case** that returns directly,
2. a **recursive case** that moves toward the base case.

```java
static long factorial(int n) {
    if (n <= 1) return 1;            // base case
    return n * factorial(n - 1);     // smaller problem
}
```

## The call stack
Each call gets a **stack frame** (parameters, locals, return address). Too deep → `StackOverflowError` (default stack allows a few thousand to tens of thousands of frames). Java does **not** optimise tail calls.

## Recursion vs iteration
Recursion is natural for trees, divide and conquer (merge sort, quick sort, binary search), backtracking, and mathematical definitions. Loops use less memory. **Memoization** (caching results) turns exponential recursion like naive Fibonacci into linear time.

## Examples

### Example 1: Classic recursive methods  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static long factorial(int n)       { return n <= 1 ? 1 : n * factorial(n - 1); }
    static int sumDigits(int n)        { return n == 0 ? 0 : n % 10 + sumDigits(n / 10); }
    static int gcd(int a, int b)       { return b == 0 ? a : gcd(b, a % b); }
    static double power(double x, int n) {
        if (n == 0) return 1;
        if (n < 0) return 1 / power(x, -n);
        double half = power(x, n / 2);
        return n % 2 == 0 ? half * half : half * half * x;
    }
    static String reverse(String s)    { return s.isEmpty() ? "" : reverse(s.substring(1)) + s.charAt(0); }
    static boolean isPalindrome(String s) {
        if (s.length() < 2) return true;
        return s.charAt(0) == s.charAt(s.length() - 1) && isPalindrome(s.substring(1, s.length() - 1));
    }
    static String toBinary(int n)      { return n < 2 ? String.valueOf(n) : toBinary(n / 2) + n % 2; }

    public static void main(String[] args) {
        System.out.println("20! = " + factorial(20));
        System.out.println("sumDigits(98765) = " + sumDigits(98765));
        System.out.println("gcd(1071, 462) = " + gcd(1071, 462));
        System.out.println("2^-3 = " + power(2, -3) + ", 3^13 = " + power(3, 13));
        System.out.println("reverse(\"recursion\") = " + reverse("recursion"));
        System.out.println("isPalindrome(\"malayalam\") = " + isPalindrome("malayalam"));
        System.out.println("toBinary(37) = " + toBinary(37));
    }
}
```

### Example 2: Memoization: from exponential to linear time  ([`Example2.java`](Example2.java))

```java
import java.util.HashMap;
import java.util.Map;

public class Example2 {
    static long calls = 0;

    static long fibSlow(int n) {
        calls++;
        return n < 2 ? n : fibSlow(n - 1) + fibSlow(n - 2);
    }

    static final Map<Integer, Long> memo = new HashMap<>();

    static long fibMemo(int n) {
        calls++;
        if (n < 2) return n;
        Long cached = memo.get(n);
        if (cached != null) return cached;
        long value = fibMemo(n - 1) + fibMemo(n - 2);
        memo.put(n, value);
        return value;
    }

    public static void main(String[] args) {
        calls = 0;
        System.out.println("fibSlow(32) = " + fibSlow(32) + " with " + calls + " calls");
        calls = 0;
        System.out.println("fibMemo(32) = " + fibMemo(32) + " with " + calls + " calls");
        calls = 0;
        System.out.println("fibMemo(90) = " + fibMemo(90) + " with " + calls + " more calls");
    }
}
```

### Example 3: StackOverflowError and the call depth  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    static int depth = 0;

    static void dive() {
        depth++;
        dive();                         // no base case!
    }

    static int countDown(int n) { return n == 0 ? 0 : 1 + countDown(n - 1); }

    public static void main(String[] args) {
        System.out.println("countDown(5000) = " + countDown(5000));
        try {
            dive();
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError after about " + (depth / 1000) * 1000 + " calls");
        }
    }
}
```

## Practice

1. Write a recursive method that counts how many times a character occurs in a string.
2. Write a recursive binary search.
3. Print all subsets of {a, b, c, d} recursively.
4. Compute nCr with recursion and memoization for n = 50, r = 25.

---

[⬅ Day 028](../Day-028-Method-Overloading-Varargs-and-Scope/README.md) · [🏠 Home](../README.md) · [Day 030 ➡](../Day-030-Recursion-Problems-Tower-of-Hanoi-Permutations-and-Backtracking/README.md)
