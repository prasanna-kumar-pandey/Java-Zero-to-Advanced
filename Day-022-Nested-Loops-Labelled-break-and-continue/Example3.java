// Day 022 · Nested Loops, Labelled break and continue
// Leaving nested loops with return from a method
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
