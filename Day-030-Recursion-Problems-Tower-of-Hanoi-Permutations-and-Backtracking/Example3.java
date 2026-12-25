// Day 030 · Recursion Problems: Tower of Hanoi, Permutations and Backtracking
// N-Queens and a maze solved by backtracking
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
