# Day 017 · Practice Day: Programs with Input, Output and Operators

_Basics_

## Putting the basics together
No new concepts today: classic beginner programs that use variables, input, operators and formatting. For each one:
1. Identify inputs and outputs.
2. Write the formula.
3. Choose types (`int`, `long`, `double`).
4. Code it, test with values you can check by hand, then try edge cases (0, negative numbers, very large numbers).

## Problems in the examples
- Simple and compound interest, EMI of a loan
- BMI calculator with categories
- Temperature conversion table
- Time and distance calculations
- Ohm's law, series and parallel resistance, power and energy cost

## Examples

### Example 1: Loan EMI calculator  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: BMI calculator with categories  ([`Example2.java`](Example2.java))

```java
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
```

### Example 3: Appliance energy cost for a month  ([`Example3.java`](Example3.java))

```java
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
```

## Practice

1. Read the radius of a sphere and print its surface area and volume.
2. Convert a speed in km/h to m/s and to knots.
3. Read a 4-digit number and print it reversed using `/` and `%`.
4. Compute the cost of charging an electric scooter battery (2.5 kWh) from 20% to 100% at Rs 8 per unit with 90% charger efficiency.

---

[⬅ Day 016](../Day-016-The-Math-Class-and-Number-Utilities/README.md) · [🏠 Home](../README.md) · [Day 018 ➡](../Day-018-Decisions-with-if-else-if-and-Nested-if/README.md)
