// Day 034 · Searching and Sorting Algorithms
// Merge sort, quick sort and a timing comparison with Arrays.sort
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.Arrays;
import java.util.Random;

public class Example3 {
    static void mergeSort(int[] a, int[] tmp, int lo, int hi) {
        if (hi - lo < 1) return;
        int mid = (lo + hi) >>> 1;
        mergeSort(a, tmp, lo, mid);
        mergeSort(a, tmp, mid + 1, hi);
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) tmp[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        while (i <= mid) tmp[k++] = a[i++];
        while (j <= hi) tmp[k++] = a[j++];
        System.arraycopy(tmp, lo, a, lo, hi - lo + 1);
    }

    static void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int pivot = a[(lo + hi) >>> 1], i = lo, j = hi;
        while (i <= j) {                                 // Hoare-style partition
            while (a[i] < pivot) i++;
            while (a[j] > pivot) j--;
            if (i <= j) { int t = a[i]; a[i] = a[j]; a[j] = t; i++; j--; }
        }
        quickSort(a, lo, j);
        quickSort(a, i, hi);
    }

    public static void main(String[] args) {
        int n = 200_000;
        int[] base = new Random(1).ints(n, 0, 1_000_000).toArray();
        int[] a = base.clone(), b = base.clone(), c = base.clone();

        long t0 = System.nanoTime();
        mergeSort(a, new int[n], 0, n - 1);
        long t1 = System.nanoTime();
        quickSort(b, 0, n - 1);
        long t2 = System.nanoTime();
        Arrays.sort(c);
        long t3 = System.nanoTime();
        System.out.printf("merge %d ms, quick %d ms, Arrays.sort %d ms%n", (t1 - t0) / 1_000_000, (t2 - t1) / 1_000_000, (t3 - t2) / 1_000_000);
        System.out.println("all equal: " + (Arrays.equals(a, c) && Arrays.equals(b, c)));
        System.out.println("first five: " + Arrays.toString(Arrays.copyOf(c, 5)));
    }
}
