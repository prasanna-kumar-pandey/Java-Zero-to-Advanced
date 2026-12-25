// Day 035 · Classic Array Problems
// Missing number, majority element and leaders
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        int[] a = {1, 2, 4, 6, 3, 7, 8};
        int n = a.length + 1, sum = 0;
        for (int v : a) sum += v;
        System.out.println("missing number: " + (n * (n + 1) / 2 - sum));

        int[] votes = {2, 2, 1, 1, 2, 2, 3, 2};
        int candidate = 0, count = 0;
        for (int v : votes) {
            if (count == 0) candidate = v;
            count += v == candidate ? 1 : -1;
        }
        System.out.println("majority candidate: " + candidate);

        int[] b = {16, 17, 4, 3, 5, 2};
        StringBuilder leaders = new StringBuilder();
        int maxRight = Integer.MIN_VALUE;
        for (int i = b.length - 1; i >= 0; i--)
            if (b[i] > maxRight) { maxRight = b[i]; leaders.insert(0, b[i] + " "); }
        System.out.println("leaders: " + leaders);
    }
}
