# Day 022 · Nested Loops, Labelled break and continue

_Control Flow_

## Nested loops
The inner loop runs completely for each iteration of the outer loop (n × m iterations). Used for tables, matrices, patterns and comparing pairs.

## break and continue
- `break` leaves the **innermost** loop (or switch).
- `continue` skips to the next iteration of the innermost loop.

## Labelled break and continue (Java has no goto)
```java
outer:
for (int i = 0; i < n; i++) {
    for (int j = 0; j < m; j++) {
        if (grid[i][j] == target) break outer;      // leaves BOTH loops
        if (grid[i][j] < 0) continue outer;         // next i
    }
}
```
A label is an identifier followed by `:` placed right before a loop.

## return
`return` leaves the whole method — often the clearest way out of nested loops: put the loops in a method.

## Examples

### Example 1: Multiplication grid and pairs with a given sum  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        System.out.print("   |");
        for (int j = 1; j <= 9; j++) System.out.printf("%4d", j);
        System.out.println("\n---+" + "-".repeat(36));
        for (int i = 1; i <= 9; i++) {
            System.out.printf("%2d |", i);
            for (int j = 1; j <= 9; j++) System.out.printf("%4d", i * j);
            System.out.println();
        }

        int[] a = {3, 8, 1, 6, 5, 2, 7};
        System.out.print("pairs with sum 9:");
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                if (a[i] + a[j] == 9) System.out.print(" (" + a[i] + "," + a[j] + ")");
        System.out.println();
    }
}
```

### Example 2: Labelled break and continue  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        int[][] readings = {
            {230, 231, 229, 232},
            {228, -1, 230, 231},            // -1 = sensor fault in this row
            {233, 236, 262, 229},           // 262 = over-voltage
            {230, 230, 231, 230},
        };

        scan:
        for (int row = 0; row < readings.length; row++) {
            for (int col = 0; col < readings[row].length; col++) {
                int v = readings[row][col];
                if (v < 0) {
                    System.out.println("row " + row + ": faulty sensor, skipping the rest of this row");
                    continue scan;                  // next row
                }
                if (v > 253) {
                    System.out.println("row " + row + " col " + col + ": over-voltage " + v + " V, stopping the scan");
                    break scan;                     // leave both loops
                }
            }
            System.out.println("row " + row + ": all readings OK");
        }
    }
}
```

### Example 3: Leaving nested loops with return from a method  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    record Position(int row, int col) { }

    static Position find(char[][] grid, char target) {
        for (int r = 0; r < grid.length; r++)
            for (int c = 0; c < grid[r].length; c++)
                if (grid[r][c] == target) return new Position(r, c);   // leaves both loops
        return null;
    }

    public static void main(String[] args) {
        char[][] maze = {
            "#########".toCharArray(),
            "#S..#...#".toCharArray(),
            "#.#.#.#.#".toCharArray(),
            "#...#.#E#".toCharArray(),
            "#########".toCharArray(),
        };
        System.out.println("start at " + find(maze, 'S'));
        System.out.println("exit at  " + find(maze, 'E'));
        System.out.println("key at   " + find(maze, 'K'));
    }
}
```

## Practice

1. Print all prime numbers below 100 using nested loops and `continue outer`.
2. Find the first pair of numbers in a 2D array whose product is 72 and stop with `break outer`.
3. Print all Pythagorean triples with sides up to 50.
4. Rewrite example 2 without labels (using a boolean flag or a method).

---

[⬅ Day 021](../Day-021-Loops-for-and-the-Enhanced-for-each/README.md) · [🏠 Home](../README.md) · [Day 023 ➡](../Day-023-Pattern-Programs/README.md)
