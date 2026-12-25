// Day 034 · Searching and Sorting Algorithms
// Bubble, selection and insertion sort
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Arrays;

public class Example2 {
    static void bubble(int[] a) {
        for (int pass = 0; pass < a.length - 1; pass++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - 1 - pass; j++)
                if (a[j] > a[j + 1]) { int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t; swapped = true; }
            if (!swapped) break;
        }
    }

    static void selection(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) if (a[j] < a[min]) min = j;
            int t = a[i]; a[i] = a[min]; a[min] = t;
        }
    }

    static void insertion(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i], j = i - 1;
            while (j >= 0 && a[j] > key) a[j + 1] = a[j--];
            a[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] data = {64, 25, 12, 22, 11, 90, 3};
        int[] a = data.clone(), b = data.clone(), c = data.clone();
        bubble(a); selection(b); insertion(c);
        System.out.println("bubble   : " + Arrays.toString(a));
        System.out.println("selection: " + Arrays.toString(b));
        System.out.println("insertion: " + Arrays.toString(c));
    }
}
