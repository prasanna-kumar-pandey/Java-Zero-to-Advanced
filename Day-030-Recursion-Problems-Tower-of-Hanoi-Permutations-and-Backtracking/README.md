# Day 030 · Recursion Problems: Tower of Hanoi, Permutations and Backtracking

_Methods_

## Backtracking
Build a solution step by step; when a choice leads to a dead end, **undo it** and try the next option:
```
solve(state):
    if state is complete: record it; return
    for each choice:
        if valid(choice): apply(choice); solve(next state); undo(choice)
```
Used for puzzles (N-Queens, Sudoku, mazes), generating permutations and combinations, and search problems.

## Problems in this lesson
- **Tower of Hanoi**: 2ⁿ − 1 moves
- **Permutations** of a string (n! results)
- **Combinations / subset sum**: choose items reaching a target
- **N-Queens** and a **rat in a maze**
- **Flood fill** (paint bucket tool)

## Examples

### Example 1: Tower of Hanoi and string permutations  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example1 {
    static int moves = 0;

    static void hanoi(int n, char from, char to, char via) {
        if (n == 0) return;
        hanoi(n - 1, from, via, to);
        moves++;
        if (moves <= 7) System.out.println("move " + moves + ": disk " + n + " " + from + " -> " + to);
        hanoi(n - 1, via, to, from);
    }

    static void permute(String prefix, String rest, List<String> out) {
        if (rest.isEmpty()) { out.add(prefix); return; }
        for (int i = 0; i < rest.length(); i++)
            permute(prefix + rest.charAt(i), rest.substring(0, i) + rest.substring(i + 1), out);
    }

    public static void main(String[] args) {
        hanoi(4, 'A', 'C', 'B');                          // only the first 7 moves are printed
        System.out.println("total moves for 4 disks: " + moves + " (2^4 - 1)");

        List<String> perms = new ArrayList<>();
        permute("", "RYB", perms);
        System.out.println("phase sequences: " + perms);
    }
}
```

### Example 2: Subset sum: choose loads that exactly match the generator capacity  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    static final String[] names = {"Pump", "Lights", "Fan bank", "Heater", "Lift", "Computers"};
    static final int[] kw = {7, 3, 5, 9, 11, 4};

    static void choose(int index, int remaining, List<String> chosen, List<String> solutions) {
        if (remaining == 0) { solutions.add(String.join(" + ", chosen)); return; }
        if (index == kw.length || remaining < 0) return;
        chosen.add(names[index] + "(" + kw[index] + ")");          // take this load
        choose(index + 1, remaining - kw[index], chosen, solutions);
        chosen.remove(chosen.size() - 1);                         // undo (backtrack)
        choose(index + 1, remaining, chosen, solutions);           // skip this load
    }

    public static void main(String[] args) {
        int capacity = 20;
        List<String> solutions = new ArrayList<>();
        choose(0, capacity, new ArrayList<>(), solutions);
        System.out.println("combinations using exactly " + capacity + " kW:");
        solutions.forEach(s -> System.out.println("  " + s));
    }
}
```

### Example 3: N-Queens and a maze solved by backtracking  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    static int solutions = 0;

    static void queens(int[] col, int row) {
        int n = col.length;
        if (row == n) {
            if (++solutions == 1) {
                for (int r = 0; r < n; r++) System.out.println(". ".repeat(col[r]) + "Q " + ". ".repeat(n - col[r] - 1));
            }
            return;
        }
        for (int c = 0; c < n; c++) {
            boolean safe = true;
            for (int r = 0; r < row; r++)
                if (col[r] == c || Math.abs(col[r] - c) == row - r) { safe = false; break; }
            if (safe) { col[row] = c; queens(col, row + 1); }
        }
    }

    static boolean solveMaze(char[][] m, int r, int c) {
        if (r < 0 || c < 0 || r >= m.length || c >= m[0].length) return false;
        if (m[r][c] == 'E') return true;
        if (m[r][c] != '.' && m[r][c] != 'S') return false;
        m[r][c] = '*';                                              // mark the path
        if (solveMaze(m, r + 1, c) || solveMaze(m, r, c + 1) || solveMaze(m, r - 1, c) || solveMaze(m, r, c - 1))
            return true;
        m[r][c] = '.';                                              // dead end: undo
        return false;
    }

    public static void main(String[] args) {
        queens(new int[8], 0);
        System.out.println("8 queens: " + solutions + " solutions");

        char[][] maze = {"S.#....".toCharArray(), ".##.##.".toCharArray(), "....#..".toCharArray(),
                         "##.##.#".toCharArray(), "...#..E".toCharArray()};
        boolean ok = solveMaze(maze, 0, 0);
        maze[0][0] = 'S';
        System.out.println("maze solved: " + ok);
        for (char[] row : maze) System.out.println(new String(row));
    }
}
```

## Practice

1. Print all combinations of 3 items out of 5.
2. Solve a 4×4 Sudoku with backtracking.
3. Implement flood fill on a grid of characters.
4. Generate all valid strings of n pairs of balanced parentheses.

---

[⬅ Day 029](../Day-029-Recursion/README.md) · [🏠 Home](../README.md) · [Day 031 ➡](../Day-031-Arrays-Creating-Accessing-and-Iterating/README.md)
