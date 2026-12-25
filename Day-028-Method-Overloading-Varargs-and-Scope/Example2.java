// Day 028 · Method Overloading, Varargs and Scope
// Varargs methods
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    static int sum(int... values) {
        int s = 0;
        for (int v : values) s += v;
        return s;
    }

    static double average(String label, double... values) {
        if (values.length == 0) return 0;
        double s = 0;
        for (double v : values) s += v;
        System.out.printf("%s: %d values%n", label, values.length);
        return s / values.length;
    }

    static String joinWith(String sep, Object... parts) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) sb.append(i == 0 ? "" : sep).append(parts[i]);
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(sum() + " " + sum(5) + " " + sum(1, 2, 3, 4) + " " + sum(new int[] {10, 20}));
        System.out.printf("%.2f%n", average("voltages", 229.5, 231.0, 230.4));
        System.out.println(joinWith(" -> ", "Generation", "Transmission", "Distribution", 3, 'X'));
    }
}
