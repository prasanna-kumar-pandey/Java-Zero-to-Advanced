// Day 017 · Practice Day: Programs with Input, Output and Operators
// Appliance energy cost for a month
// Run: java Example3.java        (or: javac Example3.java && java Example3)
// Input: 4
// Input: Fan 75 12
// Input: LED 9 8
// Input: Fridge 150 24
// Input: AC 1500 6
import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Number of appliances: ");
        int n = in.nextInt();
        double totalKwh = 0;
        System.out.printf("%n%-8s %7s %6s %10s%n", "Name", "Watts", "Hours", "kWh/month");
        for (int i = 0; i < n; i++) {
            String name = in.next();
            double watts = in.nextDouble(), hours = in.nextDouble();
            double kwh = watts * hours * 30 / 1000;
            totalKwh += kwh;
            System.out.printf("%-8s %7.0f %6.1f %10.2f%n", name, watts, hours, kwh);
        }
        double rate = 7.0;
        System.out.printf("Total %.2f kWh x Rs %.2f = Rs %,.2f per month%n", totalKwh, rate, totalKwh * rate);
    }
}
