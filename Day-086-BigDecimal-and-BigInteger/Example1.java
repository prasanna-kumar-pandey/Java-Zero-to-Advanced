// Day 086 · BigDecimal and BigInteger
// double vs BigDecimal for money
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Example1 {
    public static void main(String[] args) {
        double d = 0;
        for (int i = 0; i < 10; i++) d += 0.1;
        System.out.println("double: 0.1 added 10 times = " + d);

        BigDecimal b = BigDecimal.ZERO;
        for (int i = 0; i < 10; i++) b = b.add(new BigDecimal("0.1"));
        System.out.println("BigDecimal: " + b);

        System.out.println("new BigDecimal(0.1) = " + new BigDecimal(0.1) + "  <- never construct from a double");
        System.out.println("BigDecimal.valueOf(0.1) = " + BigDecimal.valueOf(0.1));

        BigDecimal a1 = new BigDecimal("2.0"), a2 = new BigDecimal("2.00");
        System.out.println("2.0 equals 2.00? " + a1.equals(a2) + ", compareTo == 0? " + (a1.compareTo(a2) == 0));
        try {
            BigDecimal.ONE.divide(BigDecimal.valueOf(3));
        } catch (ArithmeticException e) {
            System.out.println("1/3 without rounding: " + e.getMessage());
        }
        System.out.println("1/3 to 4 places: " + BigDecimal.ONE.divide(BigDecimal.valueOf(3), 4, RoundingMode.HALF_UP));
    }
}
