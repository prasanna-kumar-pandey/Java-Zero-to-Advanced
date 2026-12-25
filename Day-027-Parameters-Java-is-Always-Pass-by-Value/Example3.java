// Day 027 · Parameters: Java is Always Pass-by-Value
// Returning several values with a record
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    record Stats(double min, double max, double mean, double stdDev) { }

    static Stats stats(double[] x) {
        double min = x[0], max = x[0], sum = 0, sumSq = 0;
        for (double v : x) {
            min = Math.min(min, v);
            max = Math.max(max, v);
            sum += v;
            sumSq += v * v;
        }
        double mean = sum / x.length;
        return new Stats(min, max, mean, Math.sqrt(sumSq / x.length - mean * mean));
    }

    record QuotientRemainder(int q, int r) { }

    static QuotientRemainder divide(int a, int b) { return new QuotientRemainder(a / b, a % b); }

    public static void main(String[] args) {
        Stats s = stats(new double[] {229.5, 231.0, 230.2, 228.7, 232.1, 230.0});
        System.out.println(s);
        System.out.printf("mean %.2f V, spread %.3f V%n", s.mean(), s.stdDev());
        QuotientRemainder qr = divide(47, 5);
        System.out.println("47 / 5 -> quotient " + qr.q() + ", remainder " + qr.r());
    }
}
