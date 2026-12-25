// Day 057 · Records (Java 16)
// A record with validation, extra methods and value equality
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.HashSet;
import java.util.Set;

record Complex(double re, double im) {
    Complex {
        if (Double.isNaN(re) || Double.isNaN(im)) throw new IllegalArgumentException("NaN part");
    }

    static Complex polar(double magnitude, double angleDeg) {
        double a = Math.toRadians(angleDeg);
        return new Complex(magnitude * Math.cos(a), magnitude * Math.sin(a));
    }

    Complex plus(Complex o) { return new Complex(re + o.re, im + o.im); }
    Complex times(Complex o) { return new Complex(re * o.re - im * o.im, re * o.im + im * o.re); }
    double magnitude() { return Math.hypot(re, im); }
    double angleDeg() { return Math.toDegrees(Math.atan2(im, re)); }

    @Override
    public String toString() { return String.format("%.2f %s j%.2f", re, im < 0 ? "-" : "+", Math.abs(im)); }
}

public class Example1 {
    public static void main(String[] args) {
        Complex v = Complex.polar(230, 0);              // phasor voltage
        Complex z = new Complex(8, 6);                  // impedance 8 + j6 ohm
        System.out.println("V = " + v + ", Z = " + z + " |Z| = " + z.magnitude() + " angle " + String.format("%.2f", z.angleDeg()));
        System.out.println("Z + Z = " + z.plus(z) + ", Z * Z = " + z.times(z));
        System.out.println("records with equal values are equal: " + new Complex(8, 6).equals(z));
        Set<Complex> set = new HashSet<>();
        set.add(z);
        set.add(new Complex(8, 6));
        System.out.println("set size " + set.size() + ", accessor re(): " + z.re());
    }
}
