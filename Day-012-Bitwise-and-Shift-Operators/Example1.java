// Day 012 · Bitwise and Shift Operators
// All bitwise and shift operators
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static String bits(int x) {
        return String.format("%8s", Integer.toBinaryString(x & 0xFF)).replace(' ', '0');
    }

    public static void main(String[] args) {
        int a = 12, b = 10;
        System.out.println("a       = " + bits(a) + " (" + a + ")");
        System.out.println("b       = " + bits(b) + " (" + b + ")");
        System.out.println("a & b   = " + bits(a & b) + " (" + (a & b) + ")");
        System.out.println("a | b   = " + bits(a | b) + " (" + (a | b) + ")");
        System.out.println("a ^ b   = " + bits(a ^ b) + " (" + (a ^ b) + ")");
        System.out.println("~a      = " + (~a));
        System.out.println("a << 2  = " + (a << 2));
        System.out.println("a >> 2  = " + (a >> 2));
        System.out.println("-16 >> 2  = " + (-16 >> 2) + ", -16 >>> 28 = " + (-16 >>> 28));
        System.out.println("1 << 33 = " + (1 << 33) + "  (shift distance taken mod 32)");
    }
}
