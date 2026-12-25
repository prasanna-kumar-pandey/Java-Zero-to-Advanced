// Day 067 · Wrapper Classes, Autoboxing and Unboxing
// The Integer cache trap and comparing wrappers
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        Integer a = 127, b = 127;
        Integer c = 128, d = 128;
        System.out.println("127 == 127 : " + (a == b) + "  (cached objects)");
        System.out.println("128 == 128 : " + (c == d) + " (different objects!)");
        System.out.println("128 equals : " + c.equals(d));
        System.out.println("intValue ==: " + (c.intValue() == d.intValue()));

        Long big = 100L;
        System.out.println("Long 100 equals Integer 100? " + big.equals(100) + " (different types)");
        System.out.println("Long 100 equals 100L? " + big.equals(100L));
    }
}
