// Day 010 · Arithmetic Operators, Integer Division and Overflow
// Division by zero: integers vs doubles
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        System.out.println("10.0 / 0  = " + (10.0 / 0));
        System.out.println("-10.0 / 0 = " + (-10.0 / 0));
        System.out.println("0.0 / 0   = " + (0.0 / 0));
        double r = Math.sqrt(-1);
        System.out.println("sqrt(-1) is NaN? " + Double.isNaN(r));
        System.out.println("NaN == NaN? " + (r == r) + "  (NaN is never equal to anything)");

        int zero = 0;
        try {
            System.out.println(10 / zero);
        } catch (ArithmeticException e) {
            System.out.println("10 / 0 with ints throws: " + e.getMessage());
        }
    }
}
