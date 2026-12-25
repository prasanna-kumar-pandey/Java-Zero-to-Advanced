# Day 014 · Keyboard Input: Scanner and BufferedReader

_Basics_

## Scanner (java.util.Scanner)
```java
Scanner in = new Scanner(System.in);
int n = in.nextInt();          // also nextDouble, nextLong, nextBoolean
String word = in.next();       // one word
String line = in.nextLine();   // the rest of the line
```
- `hasNextInt()`, `hasNext()`, `hasNextLine()` check before reading (validation, reading until the end of input).
- Wrong input type throws `InputMismatchException`.
- Create **one** Scanner for `System.in` and reuse it; don't close it if you still need System.in.

## The nextLine trap
After `nextInt()`, the Enter key's newline is still in the input; a following `nextLine()` returns an **empty string**. Fix: call `in.nextLine()` once to consume it, or read every line with `nextLine()` and parse with `Integer.parseInt`.

## BufferedReader (faster, for large input)
```java
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
String line = br.readLine();           // null at the end
int n = Integer.parseInt(line.trim());
StringTokenizer st = new StringTokenizer(br.readLine());   // split a line into tokens
```
Used in competitive programming because Scanner is slow for millions of numbers.

## Console
`System.console().readPassword()` reads a password without echo (returns null inside some IDEs).

## Examples

### Example 1: Reading different types with Scanner  ([`Example1.java`](Example1.java))

```java
// Input: Prasanna
// Input: 24 8.7 true
// Input: NIT Kurukshetra, Haryana
import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("First name: ");
        String name = in.next();
        System.out.print("Age, CGPA, hosteller (true/false): ");
        int age = in.nextInt();
        double cgpa = in.nextDouble();
        boolean hosteller = in.nextBoolean();
        in.nextLine();                               // consume the leftover newline!
        System.out.print("College: ");
        String college = in.nextLine();

        System.out.println();
        System.out.printf("%s, %d years, CGPA %.2f, hosteller: %b%nCollege: %s%n", name, age, cgpa, hosteller, college);
    }
}
```

### Example 2: Validating input and reading until the end  ([`Example2.java`](Example2.java))

```java
// Input: 45 abc 60 -5 75 x 88
import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int sum = 0, count = 0;
        while (in.hasNext()) {
            if (in.hasNextInt()) {
                int v = in.nextInt();
                if (v < 0) {
                    System.out.println("ignoring negative value " + v);
                    continue;
                }
                sum += v;
                count++;
            } else {
                System.out.println("not a number: " + in.next());
            }
        }
        System.out.printf("%d valid values, sum %d, average %.2f%n", count, sum, count == 0 ? 0.0 : (double) sum / count);
    }
}
```

### Example 3: Fast input with BufferedReader and StringTokenizer  ([`Example3.java`](Example3.java))

```java
// Input: 5
// Input: 230 231 229 232 228
// Input: EM-07 Hostel 2
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Example3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        long sum = 0;
        for (int i = 0; i < n; i++) sum += Long.parseLong(st.nextToken());
        String meterLine = br.readLine();
        String[] parts = meterLine.split(" ");
        System.out.println("average voltage = " + (double) sum / n + " V");
        System.out.println("meter " + parts[0] + " in " + parts[1] + " " + parts[2]);
        System.out.println("next readLine() at end of input: " + br.readLine());
    }
}
```

## Practice

1. Read a name (full line), age and city, and print a greeting.
2. Keep asking for marks until a valid number between 0 and 100 is entered.
3. Read n numbers with BufferedReader and print the largest.
4. Show the nextLine trap in a small program and fix it in two different ways.

---

[⬅ Day 013](../Day-013-Assignment-Increment-Decrement-and-Operator-Precedence/README.md) · [🏠 Home](../README.md) · [Day 015 ➡](../Day-015-Formatted-Output-printf-String-format-and-Formatting-Numbers/README.md)
