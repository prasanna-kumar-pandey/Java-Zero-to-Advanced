// Day 012 · Bitwise and Shift Operators
// Colours, hashing and Integer bit helpers
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        int argb = 0xFF1E90FF;                   // a colour: alpha, red, green, blue
        int red = (argb >> 16) & 0xFF, green = (argb >> 8) & 0xFF, blue = argb & 0xFF;
        System.out.println("R=" + red + " G=" + green + " B=" + blue);
        int packed = (0xFF << 24) | (255 << 16) | (165 << 8);   // orange
        System.out.printf("orange = 0x%08X%n", packed);

        int n = 0b1011_0100;
        System.out.println("bitCount=" + Integer.bitCount(n) + ", highestOneBit=" + Integer.highestOneBit(n)
                + ", trailingZeros=" + Integer.numberOfTrailingZeros(n) + ", isPowerOf2(64)=" + (Integer.bitCount(64) == 1));

        int h = "Kurukshetra".hashCode();
        System.out.println("hashCode = " + h + ", spread like HashMap: " + (h ^ (h >>> 16)));
        int x = 7, y = 9;
        x ^= y; y ^= x; x ^= y;                  // swap without a temporary
        System.out.println("swapped: x=" + x + " y=" + y);
    }
}
