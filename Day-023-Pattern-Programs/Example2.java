// Day 023 · Pattern Programs
// Number patterns: Floyd's triangle and Pascal's triangle
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        int n = 6;
        System.out.println("Floyd's triangle:");
        int k = 1;
        for (int i = 1; i <= n; i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 1; j <= i; j++) row.append(String.format("%3d", k++));
            System.out.println(row);
        }

        System.out.println("Pascal's triangle:");
        for (int i = 0; i < n; i++) {
            StringBuilder row = new StringBuilder(" ".repeat((n - i) * 2));
            long c = 1;
            for (int j = 0; j <= i; j++) {
                row.append(String.format("%4d", c));
                c = c * (i - j) / (j + 1);
            }
            System.out.println(row);
        }

        System.out.println("Palindromic number pyramid:");
        for (int i = 1; i <= 5; i++) {
            StringBuilder row = new StringBuilder(" ".repeat(5 - i));
            for (int j = 1; j <= i; j++) row.append(j);
            for (int j = i - 1; j >= 1; j--) row.append(j);
            System.out.println(row);
        }
    }
}
