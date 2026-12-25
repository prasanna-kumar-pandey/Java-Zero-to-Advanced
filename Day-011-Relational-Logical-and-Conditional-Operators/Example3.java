// Day 011 · Relational, Logical and Conditional Operators
// The ternary operator
// Run: java Example3.java        (or: javac Example3.java && java Example3)
// Input: 14 27 9
import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Three numbers: ");
        int a = in.nextInt(), b = in.nextInt(), c = in.nextInt();
        System.out.println();

        int max = a > b ? (a > c ? a : c) : (b > c ? b : c);
        System.out.println("largest = " + max);
        System.out.println(a + " is " + (a % 2 == 0 ? "even" : "odd"));

        int units = 250;
        double rate = units <= 100 ? 3.5 : units <= 200 ? 4.5 : 6.0;
        System.out.println("rate for " + units + " units = Rs " + rate);
    }
}
