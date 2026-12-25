// Day 035 · Classic Array Problems
// Kadane's algorithm, prefix sums and the Dutch national flag
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Arrays;

public class Example2 {
    public static void main(String[] args) {
        int[] profit = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int best = profit[0], cur = profit[0], start = 0, bestL = 0, bestR = 0;
        for (int i = 1; i < profit.length; i++) {
            if (cur + profit[i] < profit[i]) { cur = profit[i]; start = i; } else cur += profit[i];
            if (cur > best) { best = cur; bestL = start; bestR = i; }
        }
        System.out.println("best streak sum " + best + " from day " + bestL + " to " + bestR);

        int[] kwh = {5, 3, 8, 6, 2, 7, 4, 9};
        int[] pre = new int[kwh.length + 1];
        for (int i = 0; i < kwh.length; i++) pre[i + 1] = pre[i] + kwh[i];
        System.out.println("energy hours 2..5 = " + (pre[6] - pre[2]) + " kWh");

        int[] flags = {2, 0, 1, 2, 1, 0, 0, 2, 1};
        int lo = 0, mid = 0, hi = flags.length - 1;
        while (mid <= hi) {
            if (flags[mid] == 0) { int t = flags[lo]; flags[lo++] = flags[mid]; flags[mid++] = t; }
            else if (flags[mid] == 1) mid++;
            else { int t = flags[hi]; flags[hi--] = flags[mid]; flags[mid] = t; }
        }
        System.out.println("0s, 1s, 2s sorted in one pass: " + Arrays.toString(flags));
    }
}
