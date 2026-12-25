// Day 118 · Interview IV: Coding Problems with Clean Solutions
// Intervals, k-th largest and longest palindromic substring
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Example2 {
    static List<int[]> merge(int[][] intervals) {
        int[][] a = intervals.clone();
        Arrays.sort(a, Comparator.comparingInt(x -> x[0]));
        List<int[]> out = new ArrayList<>();
        for (int[] cur : a) {
            if (out.isEmpty() || out.get(out.size() - 1)[1] < cur[0]) out.add(cur.clone());
            else out.get(out.size() - 1)[1] = Math.max(out.get(out.size() - 1)[1], cur[1]);
        }
        return out;
    }

    static int kthLargest(int[] a, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int x : a) { heap.offer(x); if (heap.size() > k) heap.poll(); }
        return heap.peek();
    }

    static String longestPalindrome(String s) {
        int bestL = 0, bestR = 0;
        for (int c = 0; c < s.length(); c++) {
            for (int[] lr : new int[][] {{c, c}, {c, c + 1}}) {          // odd and even centres
                int l = lr[0], r = lr[1];
                while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) { l--; r++; }
                if (r - l - 1 > bestR - bestL) { bestL = l + 1; bestR = r; }
            }
        }
        return s.substring(bestL, bestR);
    }

    public static void main(String[] args) {
        int[][] shutdowns = {{9, 11}, {1, 3}, {2, 6}, {8, 10}, {15, 18}, {17, 20}};
        System.out.println("merged outage windows: " + merge(shutdowns).stream().map(Arrays::toString).toList());
        int[] loads = {42, 87, 15, 66, 93, 28, 71, 55};
        System.out.println("3rd largest load: " + kthLargest(loads, 3));
        for (String s : new String[] {"babad", "forgeeksskeegfor", "malayalam is a palindrome", "ab"})
            System.out.println("longest palindrome in \"" + s + "\": \"" + longestPalindrome(s) + "\"");
    }
}
