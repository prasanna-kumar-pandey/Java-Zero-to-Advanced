// Day 036 · Command-Line Arguments
// A command-line calculator with usage and exit codes
// Run: java Example2.java        (or: javac Example2.java && java Example2)
// Args: 12.5 x 4
public class Example2 {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.err.println("usage: java Example2 <number> <+|-|x|/> <number>");
            System.exit(1);
        }
        double a, b;
        try {
            a = Double.parseDouble(args[0]);
            b = Double.parseDouble(args[2]);
        } catch (NumberFormatException e) {
            System.err.println("not a number: " + e.getMessage());
            System.exit(2);
            return;
        }
        double r = switch (args[1]) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "x", "*" -> a * b;
            case "/" -> b == 0 ? Double.NaN : a / b;
            default -> { System.err.println("unknown operator " + args[1]); System.exit(3); yield 0; }
        };
        System.out.println(a + " " + args[1] + " " + b + " = " + r);
    }
}
