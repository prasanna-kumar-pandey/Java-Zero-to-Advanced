# Day 023 · Pattern Programs

_Control Flow_

## Method
1. Count the rows (outer loop).
2. For each row, find what is printed and how many times: spaces, stars, numbers, letters.
3. Express each count as a formula in the row number.
4. Use one inner loop per part — or `String.repeat` (Java 11), which makes many patterns one-liners.

## Patterns in this lesson
Pyramids, diamonds, hollow shapes, number triangles, Floyd's and Pascal's triangles, letter pyramids, a spiral and a checkerboard.

## Examples

### Example 1: Star patterns with loops and with String.repeat  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        int n = 5;
        System.out.println("Pyramid:");
        for (int i = 1; i <= n; i++)
            System.out.println(" ".repeat(n - i) + "*".repeat(2 * i - 1));

        System.out.println("Diamond:");
        for (int i = 1; i <= n; i++) System.out.println(" ".repeat(n - i) + "* ".repeat(i));
        for (int i = n - 1; i >= 1; i--) System.out.println(" ".repeat(n - i) + "* ".repeat(i));

        System.out.println("Hollow rectangle:");
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 10; j++)
                System.out.print(i == 1 || i == 4 || j == 1 || j == 10 ? "#" : " ");
            System.out.println();
        }

        System.out.println("Hourglass:");
        for (int i = n; i >= 1; i--) System.out.println(" ".repeat(n - i) + "*".repeat(2 * i - 1));
        for (int i = 2; i <= n; i++) System.out.println(" ".repeat(n - i) + "*".repeat(2 * i - 1));
    }
}
```

### Example 2: Number patterns: Floyd's triangle and Pascal's triangle  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        int n = 6;
        System.out.println("Floyd's triangle:");
        int k = 1;
        for (int i = 1; i <= n; i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 1; j <= i; j++) row.append(String.format("%3d", k++));
            System.out.println(row);
        }

        System.out.println("Pascal's triangle:");
        for (int i = 0; i < n; i++) {
            StringBuilder row = new StringBuilder(" ".repeat((n - i) * 2));
            long c = 1;
            for (int j = 0; j <= i; j++) {
                row.append(String.format("%4d", c));
                c = c * (i - j) / (j + 1);
            }
            System.out.println(row);
        }

        System.out.println("Palindromic number pyramid:");
        for (int i = 1; i <= 5; i++) {
            StringBuilder row = new StringBuilder(" ".repeat(5 - i));
            for (int j = 1; j <= i; j++) row.append(j);
            for (int j = i - 1; j >= 1; j--) row.append(j);
            System.out.println(row);
        }
    }
}
```

### Example 3: Letter patterns, a checkerboard and a number spiral  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            StringBuilder row = new StringBuilder(" ".repeat(4 - i));
            for (char c = 'A'; c <= 'A' + i; c++) row.append(c);
            for (char c = (char) ('A' + i - 1); c >= 'A'; c--) row.append(c);
            System.out.println(row);
        }

        for (int r = 0; r < 4; r++) {
            StringBuilder row = new StringBuilder();
            for (int c = 0; c < 8; c++) row.append((r + c) % 2 == 0 ? "##" : "  ");
            System.out.println(row);
        }

        int size = 5;
        int[][] spiral = new int[size][size];
        int value = 1, top = 0, bottom = size - 1, left = 0, right = size - 1;
        while (value <= size * size) {
            for (int c = left; c <= right; c++) spiral[top][c] = value++;
            top++;
            for (int r = top; r <= bottom; r++) spiral[r][right] = value++;
            right--;
            for (int c = right; c >= left; c--) spiral[bottom][c] = value++;
            bottom--;
            for (int r = bottom; r >= top; r--) spiral[r][left] = value++;
            left++;
        }
        for (int[] row : spiral) {
            for (int v : row) System.out.printf("%3d", v);
            System.out.println();
        }
    }
}
```

## Practice

1. Print a hollow diamond.
2. Print the pattern 1, 2 2, 3 3 3, … up to n.
3. Print a butterfly pattern of stars.
4. Print the letter Z with stars for any size n.

---

[⬅ Day 022](../Day-022-Nested-Loops-Labelled-break-and-continue/README.md) · [🏠 Home](../README.md) · [Day 024 ➡](../Day-024-Number-Programs-Primes-Perfect-Numbers-GCD-LCM-Fibonacci-and-Base-Conversion/README.md)
