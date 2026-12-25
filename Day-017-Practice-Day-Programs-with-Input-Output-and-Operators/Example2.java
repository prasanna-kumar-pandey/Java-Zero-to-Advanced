// Day 017 · Practice Day: Programs with Input, Output and Operators
// BMI calculator with categories
// Run: java Example2.java        (or: javac Example2.java && java Example2)
// Input: 72 1.75
import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Weight (kg) and height (m): ");
        double w = in.nextDouble(), h = in.nextDouble();
        double bmi = w / (h * h);
        String category = bmi < 18.5 ? "underweight" : bmi < 25 ? "normal" : bmi < 30 ? "overweight" : "obese";
        System.out.printf("%nBMI = %.1f (%s)%n", bmi, category);
        double low = 18.5 * h * h, high = 24.9 * h * h;
        System.out.printf("healthy weight range for %.2f m: %.1f - %.1f kg%n", h, low, high);
    }
}
