// Day 034 · Searching and Sorting Algorithms
// Linear and binary search (iterative and recursive)
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static int linear(int[] a, int key) {
        for (int i = 0; i < a.length; i++) if (a[i] == key) return i;
        return -1;
    }

    static int binary(int[] a, int key) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;                 // unsigned shift avoids overflow of lo + hi
            if (a[mid] == key) return mid;
            if (a[mid] < key) lo = mid + 1; else hi = mid - 1;
        }
        return -1;
    }

    static int binaryRec(int[] a, int key, int lo, int hi) {
        if (lo > hi) return -1;
        int mid = (lo + hi) >>> 1;
        if (a[mid] == key) return mid;
        return a[mid] < key ? binaryRec(a, key, mid + 1, hi) : binaryRec(a, key, lo, mid - 1);
    }

    public static void main(String[] args) {
        int[] unsorted = {41, 17, 63, 8, 29, 55};
        int[] sorted = {3, 8, 15, 21, 27, 34, 42, 56, 61, 77, 85, 93};
        System.out.println("linear 29 -> " + linear(unsorted, 29) + ", linear 30 -> " + linear(unsorted, 30));
        System.out.println("binary 61 -> " + binary(sorted, 61) + ", binary 20 -> " + binary(sorted, 20));
        System.out.println("recursive 85 -> " + binaryRec(sorted, 85, 0, sorted.length - 1));
    }
}
