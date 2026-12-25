// Day 118 · Interview IV: Coding Problems with Clean Solutions
// atoi with overflow handling and binary search on the answer
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    static int atoi(String s) {
        int i = 0, n = s.length(), sign = 1;
        long result = 0;
        while (i < n && s.charAt(i) == ' ') i++;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) sign = s.charAt(i++) == '-' ? -1 : 1;
        while (i < n && Character.isDigit(s.charAt(i))) {
            result = result * 10 + (s.charAt(i++) - '0');
            if (sign * result > Integer.MAX_VALUE) return Integer.MAX_VALUE;   // clamp instead of overflowing
            if (sign * result < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        }
        return (int) (sign * result);
    }

    static boolean canShip(int[] weights, int days, int capacity) {
        int used = 1, load = 0;
        for (int w : weights) {
            if (load + w > capacity) { used++; load = 0; }
            load += w;
        }
        return used <= days;
    }

    static int minCapacity(int[] weights, int days) {
        int lo = 0, hi = 0;
        for (int w : weights) { lo = Math.max(lo, w); hi += w; }
        while (lo < hi) {                                     // binary search on the answer
            int mid = (lo + hi) >>> 1;
            if (canShip(weights, days, mid)) hi = mid; else lo = mid + 1;
        }
        return lo;
    }

    public static void main(String[] args) {
        for (String s : new String[] {"42", "   -042", "1337c0d3", "words 987", "-91283472332", "+2147483647", ""})
            System.out.printf("atoi(\"%s\") = %d%n", s, atoi(s));
        int[] transformerTonnes = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("smallest truck capacity to move all transformers in 5 trips: " + minCapacity(transformerTonnes, 5) + " t");
    }
}
