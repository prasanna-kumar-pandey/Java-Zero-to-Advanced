// Day 023 · Pattern Programs
// Letter patterns, a checkerboard and a number spiral
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
