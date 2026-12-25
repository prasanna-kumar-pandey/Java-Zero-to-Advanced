// Day 033 · Two-Dimensional and Jagged Arrays
// Matrix operations: transpose, multiply, row and column sums
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.Arrays;

public class Example1 {
    static int[][] multiply(int[][] a, int[][] b) {
        int[][] c = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < b[0].length; j++)
                for (int k = 0; k < b.length; k++)
                    c[i][j] += a[i][k] * b[k][j];
        return c;
    }

    static int[][] transpose(int[][] a) {
        int[][] t = new int[a[0].length][a.length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++) t[j][i] = a[i][j];
        return t;
    }

    public static void main(String[] args) {
        int[][] a = {{1, 2, 3}, {4, 5, 6}};
        int[][] b = {{7, 8}, {9, 10}, {11, 12}};
        System.out.println("A x B = " + Arrays.deepToString(multiply(a, b)));
        System.out.println("A^T   = " + Arrays.deepToString(transpose(a)));

        for (int[] row : a) System.out.print(Arrays.stream(row).sum() + " ");
        System.out.println("<- row sums");
        for (int j = 0; j < a[0].length; j++) {
            int s = 0;
            for (int[] row : a) s += row[j];
            System.out.print(s + " ");
        }
        System.out.println("<- column sums");
    }
}
