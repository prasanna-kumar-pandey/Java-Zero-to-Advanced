// Day 036 · Command-Line Arguments
// Printing and converting command-line arguments
// Run: java Example1.java        (or: javac Example1.java && java Example1)
// Args: 230 0.92 "power meter" 15
public class Example1 {
    public static void main(String[] args) {
        System.out.println("number of arguments: " + args.length);
        for (int i = 0; i < args.length; i++) System.out.println("args[" + i + "] = " + args[i]);
        if (args.length >= 2) {
            double volts = Double.parseDouble(args[0]);
            double pf = Double.parseDouble(args[1]);
            System.out.printf("power at 10 A = %.1f W%n", volts * 10 * pf);
        }
    }
}
