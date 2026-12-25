// Day 020 · Loops: while and do-while
// Menu with do-while and input validation
// Run: java Example3.java        (or: javac Example3.java && java Example3)
// Input: 5
// Input: 1 230
// Input: 2 0.85
// Input: 3
// Input: 0
import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double voltage = 0, pf = 1;
        int choice;
        do {
            System.out.print("\n1 Set voltage  2 Set power factor  3 Show power for 10 A  0 Exit\nChoice: ");
            choice = in.hasNextInt() ? in.nextInt() : 0;
            switch (choice) {
                case 1 -> { voltage = in.nextDouble(); System.out.println("voltage = " + voltage + " V"); }
                case 2 -> {
                    double v = in.nextDouble();
                    if (v <= 0 || v > 1) System.out.println("power factor must be in (0, 1]");
                    else { pf = v; System.out.println("power factor = " + pf); }
                }
                case 3 -> System.out.printf("P = %.1f W%n", voltage * 10 * pf);
                case 0 -> System.out.println("bye");
                default -> System.out.println("invalid choice " + choice);
            }
        } while (choice != 0);
    }
}
