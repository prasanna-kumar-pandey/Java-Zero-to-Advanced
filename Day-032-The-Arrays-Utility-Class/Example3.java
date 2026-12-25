// Day 032 · The Arrays Utility Class
// System.arraycopy for inserting and deleting
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.Arrays;

public class Example3 {
    public static void main(String[] args) {
        int[] data = new int[10];
        int size = 0;
        for (int v : new int[] {10, 20, 30, 40, 50}) data[size++] = v;

        int pos = 2, value = 25;                                  // insert 25 at index 2
        System.arraycopy(data, pos, data, pos + 1, size - pos);   // shift right (handles overlap)
        data[pos] = value;
        size++;
        System.out.println("after insert: " + Arrays.toString(Arrays.copyOf(data, size)));

        pos = 0;                                                  // delete index 0
        System.arraycopy(data, pos + 1, data, pos, size - pos - 1);
        size--;
        System.out.println("after delete: " + Arrays.toString(Arrays.copyOf(data, size)));
    }
}
