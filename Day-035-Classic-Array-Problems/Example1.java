// Day 035 · Classic Array Problems
// Second largest, rotate, and remove duplicates
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.Arrays;

public class Example1 {
    static void reverse(int[] a, int i, int j) { while (i < j) { int t = a[i]; a[i++] = a[j]; a[j--] = t; } }

    public static void main(String[] args) {
        int[] a = {12, 35, 1, 10, 34, 35};
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int v : a) {
            if (v > first) { second = first; first = v; }
            else if (v > second && v != first) second = v;
        }
        System.out.println("largest " + first + ", second largest " + second);

        int[] r = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        reverse(r, 0, r.length - 1); reverse(r, 0, k - 1); reverse(r, k, r.length - 1);
        System.out.println("rotated right by 3: " + Arrays.toString(r));

        int[] s = {1, 1, 2, 3, 3, 3, 4, 5, 5};
        int w = 1;
        for (int i = 1; i < s.length; i++) if (s[i] != s[w - 1]) s[w++] = s[i];
        System.out.println("unique: " + Arrays.toString(Arrays.copyOf(s, w)));
    }
}
