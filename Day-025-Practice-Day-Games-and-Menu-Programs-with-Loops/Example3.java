// Day 025 · Practice Day: Games and Menu Programs with Loops
// Unit converter menu
// Run: java Example3.java        (or: javac Example3.java && java Example3)
// Input: 1 100
// Input: 2 37.5
// Input: 3 5
// Input: 4 230
// Input: 9
// Input: 0
import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.print("1 km->miles  2 C->F  3 HP->kW  4 Vrms->Vpeak  0 exit: ");
            int c = in.nextInt();
            if (c == 0) break;
            if (c < 1 || c > 4) { System.out.println("\ninvalid"); continue; }
            double v = in.nextDouble();
            String result = switch (c) {
                case 1 -> "%.2f km = %.2f miles".formatted(v, v * 0.621371);
                case 2 -> "%.1f C = %.1f F".formatted(v, v * 9 / 5 + 32);
                case 3 -> "%.1f HP = %.3f kW".formatted(v, v * 0.7457);
                default -> "%.0f V rms = %.2f V peak".formatted(v, v * Math.sqrt(2));
            };
            System.out.println("\n" + result);
        }
        System.out.println("\nbye");
    }
}
