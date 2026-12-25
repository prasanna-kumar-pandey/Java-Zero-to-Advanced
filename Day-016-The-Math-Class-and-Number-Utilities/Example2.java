// Day 016 · The Math Class and Number Utilities
// Electrical calculations with Math
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        double R = 30, L = 0.1, f = 50, V = 230;
        double XL = 2 * Math.PI * f * L;
        double Z = Math.hypot(R, XL);
        double I = V / Z;
        double phi = Math.atan2(XL, R);
        System.out.printf("XL = %.2f ohm, Z = %.2f ohm, I = %.3f A%n", XL, Z, I);
        System.out.printf("phase angle = %.2f deg, power factor = %.3f%n", Math.toDegrees(phi), Math.cos(phi));
        System.out.printf("P = %.1f W, Q = %.1f VAR, S = %.1f VA%n", V * I * Math.cos(phi), V * I * Math.sin(phi), V * I);
        double vPeak = V * Math.sqrt(2);
        System.out.printf("230 V rms = %.2f V peak; capacitor charge to 63.2%% takes one tau%n", vPeak);
    }
}
