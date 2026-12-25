// Day 019 · The switch Statement and Switch Expressions
// Arrow-style switch and switch expressions with yield
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    static int daysIn(int month, int year) {
        return switch (month) {
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
                yield leap ? 29 : 28;
            }
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            default -> throw new IllegalArgumentException("invalid month " + month);
        };
    }

    public static void main(String[] args) {
        for (int m = 1; m <= 12; m++) System.out.print(daysIn(m, 2024) + " ");
        System.out.println("(2024)");

        char op = '*';
        double a = 12, b = 4;
        double result = switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*', 'x' -> a * b;
            case '/' -> a / b;
            default -> Double.NaN;
        };
        System.out.println(a + " " + op + " " + b + " = " + result);
    }
}
