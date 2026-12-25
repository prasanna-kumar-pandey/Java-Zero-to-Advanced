// Day 016 · The Math Class and Number Utilities
// Common Math methods
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        System.out.println("abs(-7.5)     = " + Math.abs(-7.5));
        System.out.println("max(3, 9)     = " + Math.max(3, 9));
        System.out.println("pow(2, 10)    = " + Math.pow(2, 10));
        System.out.println("sqrt(2)       = " + Math.sqrt(2));
        System.out.println("cbrt(27)      = " + Math.cbrt(27));
        System.out.println("log(E)        = " + Math.log(Math.E));
        System.out.println("log10(1000)   = " + Math.log10(1000));
        System.out.println("sin(30 deg)   = " + Math.sin(Math.toRadians(30)));
        System.out.println("atan2(1,1)    = " + Math.toDegrees(Math.atan2(1, 1)) + " deg");
        System.out.println("round(2.5)    = " + Math.round(2.5) + ", round(-2.5) = " + Math.round(-2.5));
        System.out.println("floor(-2.5)   = " + Math.floor(-2.5) + ", ceil(-2.5) = " + Math.ceil(-2.5));
        System.out.println("hypot(3, 4)   = " + Math.hypot(3, 4));
        System.out.println("floorDiv(-7,2)= " + Math.floorDiv(-7, 2) + " vs -7/2 = " + (-7 / 2));
        System.out.println("clamp(130, 0, 100) = " + Math.clamp(130, 0, 100));
    }
}
