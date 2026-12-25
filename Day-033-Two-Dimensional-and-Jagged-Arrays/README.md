# Day 033 · Two-Dimensional and Jagged Arrays

_Arrays_

## 2D arrays are arrays of arrays
```java
int[][] m = new int[3][4];                  // 3 rows, 4 columns, all 0
int[][] n = {{1, 2, 3}, {4, 5, 6}};
m[1][2] = 9;
m.length        // rows
m[0].length     // columns of row 0
```

## Jagged (ragged) arrays
Rows can have different lengths:
```java
int[][] tri = new int[4][];        // rows not created yet
for (int i = 0; i < 4; i++) tri[i] = new int[i + 1];
```

## Printing
`Arrays.deepToString(m)` or nested loops / for-each:
```java
for (int[] row : m) { for (int v : row) ... }
```

## Higher dimensions
`int[][][] cube = new int[2][3][4];` — e.g. [day][hour][sensor].

## Examples

### Example 1: Matrix operations: transpose, multiply, row and column sums  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: A jagged array: students with different numbers of quiz scores  ([`Example2.java`](Example2.java))

```java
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
```

### Example 3: A 3D array: hourly energy of buildings over days  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        int days = 2, buildings = 3, hours = 4;
        double[][][] kwh = new double[days][buildings][hours];
        java.util.Random r = new java.util.Random(5);
        for (int d = 0; d < days; d++)
            for (int b = 0; b < buildings; b++)
                for (int h = 0; h < hours; h++)
                    kwh[d][b][h] = 20 + b * 15 + r.nextInt(10);

        String[] names = {"Hostel", "Academic", "Workshop"};
        for (int b = 0; b < buildings; b++) {
            double total = 0;
            for (double[][] day : kwh)
                for (double v : day[b]) total += v;
            System.out.printf("%-9s %.0f kWh over %d days%n", names[b], total, days);
        }
        System.out.println("day 2, Workshop, hour 3: " + kwh[1][2][2] + " kWh");
    }
}
```

## Practice

1. Check whether a square matrix is symmetric.
2. Rotate a matrix by 90 degrees clockwise.
3. Print the elements of a matrix in spiral order.
4. Store a seating plan as a jagged array (rows with different numbers of seats) and count free seats.

---

[⬅ Day 032](../Day-032-The-Arrays-Utility-Class/README.md) · [🏠 Home](../README.md) · [Day 034 ➡](../Day-034-Searching-and-Sorting-Algorithms/README.md)
