// Day 033 · Two-Dimensional and Jagged Arrays
// A jagged array: students with different numbers of quiz scores
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        String[] names = {"Isha", "Jatin", "Komal"};
        int[][] quizzes = {
            {8, 9, 7},
            {10, 6, 9, 8, 7},
            {9},
        };
        for (int s = 0; s < names.length; s++) {
            int sum = 0;
            for (int q : quizzes[s]) sum += q;
            System.out.printf("%-6s %d quizzes, average %.2f%n", names[s], quizzes[s].length, (double) sum / quizzes[s].length);
        }

        int[][] pascal = new int[7][];
        for (int i = 0; i < pascal.length; i++) {
            pascal[i] = new int[i + 1];
            pascal[i][0] = pascal[i][i] = 1;
            for (int j = 1; j < i; j++) pascal[i][j] = pascal[i - 1][j - 1] + pascal[i - 1][j];
        }
        for (int[] row : pascal) System.out.println(java.util.Arrays.toString(row));
    }
}
