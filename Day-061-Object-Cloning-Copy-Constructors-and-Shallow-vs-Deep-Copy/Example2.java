// Day 061 · Object Cloning, Copy Constructors and Shallow vs Deep Copy
// Implementing Cloneable correctly
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Arrays;

class Matrix implements Cloneable {
    private int[][] data;

    Matrix(int[][] data) { this.data = data; }

    @Override
    public Matrix clone() {
        try {
            Matrix copy = (Matrix) super.clone();         // shallow copy of the fields
            copy.data = new int[data.length][];           // deep-copy the 2D array
            for (int i = 0; i < data.length; i++) copy.data[i] = data[i].clone();
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);                  // cannot happen: we implement Cloneable
        }
    }

    void set(int r, int c, int v) { data[r][c] = v; }

    @Override public String toString() { return Arrays.deepToString(data); }
}

public class Example2 {
    public static void main(String[] args) {
        Matrix a = new Matrix(new int[][] {{1, 2}, {3, 4}});
        Matrix b = a.clone();
        b.set(0, 0, 99);
        System.out.println("a = " + a + ", b = " + b);

        int[][] grid = {{1, 2}, {3, 4}};
        int[][] shallow = grid.clone();                   // only the outer array is copied
        shallow[1][1] = -1;
        System.out.println("grid after changing the shallow clone: " + Arrays.deepToString(grid));
    }
}
