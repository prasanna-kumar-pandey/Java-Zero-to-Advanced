// Day 017 · Practice Day: Programs with Input, Output and Operators
// Loan EMI calculator
// Run: java Example1.java        (or: javac Example1.java && java Example1)
// Input: 500000 9.5 5
import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Loan amount, annual rate %, years: ");
        double principal = in.nextDouble();
        double annualRate = in.nextDouble();
        int years = in.nextInt();
        System.out.println();

        double r = annualRate / 12 / 100;                 // monthly rate
        int n = years * 12;                               // number of months
        double emi = principal * r * Math.pow(1 + r, n) / (Math.pow(1 + r, n) - 1);
        double total = emi * n;
        System.out.printf("Monthly EMI     : Rs %,.2f%n", emi);
        System.out.printf("Total payment   : Rs %,.2f%n", total);
        System.out.printf("Total interest  : Rs %,.2f (%.1f%% of the loan)%n", total - principal, 100 * (total - principal) / principal);
    }
}
