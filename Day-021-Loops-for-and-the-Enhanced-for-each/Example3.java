// Day 021 · Loops: for and the Enhanced for-each
// A table of values: three-phase power for different loads
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        double vLine = 415;
        System.out.printf("%6s %8s %10s %10s %10s%n", "I (A)", "pf", "P (kW)", "Q (kVAR)", "S (kVA)");
        for (int current = 10; current <= 50; current += 10) {
            for (double pf = 0.8; pf <= 1.0001; pf += 0.1) {
                double s = Math.sqrt(3) * vLine * current / 1000;
                System.out.printf("%6d %8.1f %10.2f %10.2f %10.2f%n", current, pf, s * pf, s * Math.sin(Math.acos(Math.min(pf, 1))), s);
            }
        }
    }
}
