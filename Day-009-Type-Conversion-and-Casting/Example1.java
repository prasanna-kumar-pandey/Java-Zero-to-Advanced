// Day 009 · Type Conversion and Casting
// Widening, narrowing and what is lost
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        int i = 'A';                  // char -> int
        long l = i;                   // int -> long
        double d = l;                 // long -> double
        System.out.println("widening: " + i + " " + l + " " + d);

        double price = 99.99;
        int rupees = (int) price;
        System.out.println("(int) 99.99 = " + rupees + ", Math.round = " + Math.round(price));

        int big = 300;
        byte small = (byte) big;
        System.out.println("(byte) 300 = " + small + "  (300 - 256)");

        long huge = 9_876_543_210L;
        int cut = (int) huge;
        System.out.println("(int) 9876543210 = " + cut + "  (only the low 32 bits kept)");

        long precise = 123_456_789_123_456_789L;
        float approx = precise;       // allowed implicitly, but precision is lost
        System.out.println("long -> float: " + precise + " -> " + (long) approx);
    }
}
