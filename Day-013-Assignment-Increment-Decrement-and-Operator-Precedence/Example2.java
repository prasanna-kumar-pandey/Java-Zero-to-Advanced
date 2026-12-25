// Day 013 · Assignment, Increment/Decrement and Operator Precedence
// Compound assignment includes a hidden cast
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        int total = 10;
        total += 5;  total -= 3;  total *= 4;  total /= 6;  total %= 5;
        System.out.println("total = " + total);

        byte level = 120;
        level += 10;                  // (byte)(120 + 10) = -126: overflow hidden by the implicit cast
        System.out.println("byte 120 += 10 -> " + level);

        int bits = 1;
        bits <<= 4;
        bits |= 0b11;
        System.out.println("bits = " + Integer.toBinaryString(bits));
    }
}
