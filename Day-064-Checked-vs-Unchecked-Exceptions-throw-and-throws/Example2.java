// Day 064 · Checked vs Unchecked Exceptions, throw and throws
// Validating arguments with throw
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    static double emi(double principal, double annualRatePercent, int months) {
        if (principal <= 0) throw new IllegalArgumentException("principal must be positive: " + principal);
        if (annualRatePercent < 0 || annualRatePercent > 50) throw new IllegalArgumentException("unrealistic rate: " + annualRatePercent);
        if (months <= 0) throw new IllegalArgumentException("months must be positive");
        double r = annualRatePercent / 12 / 100;
        if (r == 0) return principal / months;
        double f = Math.pow(1 + r, months);
        return principal * r * f / (f - 1);
    }

    public static void main(String[] args) {
        double[][] cases = {{500_000, 8.5, 60}, {500_000, 0, 50}, {-1, 8, 12}, {200_000, 75, 24}};
        for (double[] c : cases) {
            try {
                System.out.printf("EMI(%.0f, %.1f%%, %d) = %.2f%n", c[0], c[1], (int) c[2], emi(c[0], c[1], (int) c[2]));
            } catch (IllegalArgumentException e) {
                System.out.println("rejected: " + e.getMessage());
            }
        }
    }
}
