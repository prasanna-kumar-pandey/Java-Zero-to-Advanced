// Day 014 · Keyboard Input: Scanner and BufferedReader
// Validating input and reading until the end
// Run: java Example2.java        (or: javac Example2.java && java Example2)
// Input: 45 abc 60 -5 75 x 88
import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int sum = 0, count = 0;
        while (in.hasNext()) {
            if (in.hasNextInt()) {
                int v = in.nextInt();
                if (v < 0) {
                    System.out.println("ignoring negative value " + v);
                    continue;
                }
                sum += v;
                count++;
            } else {
                System.out.println("not a number: " + in.next());
            }
        }
        System.out.printf("%d valid values, sum %d, average %.2f%n", count, sum, count == 0 ? 0.0 : (double) sum / count);
    }
}
