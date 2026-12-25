// Day 010 · Arithmetic Operators, Integer Division and Overflow
// All arithmetic operators, integer division and floorMod
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        int a = 17, b = 5;
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b) + "   (integer division)");
        System.out.println("a % b = " + (a % b));
        System.out.println("a / 5.0 = " + (a / 5.0));
        System.out.println("-7 / 2 = " + (-7 / 2) + ", -7 % 3 = " + (-7 % 3) + ", Math.floorMod(-7, 3) = " + Math.floorMod(-7, 3));
        System.out.println("10.5 % 3 = " + (10.5 % 3));

        int hour = 22, add = 5;
        System.out.println("22:00 + 5 hours = " + (hour + add) % 24 + ":00 (clock arithmetic with %)");
    }
}
