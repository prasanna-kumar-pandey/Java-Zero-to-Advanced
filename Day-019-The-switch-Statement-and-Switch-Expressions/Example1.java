// Day 019 · The switch Statement and Switch Expressions
// Classic switch with Strings and fall-through
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        String[] commands = {"start", "STOP", "pause", "reset", "jump"};
        for (String cmd : commands) {
            switch (cmd.toLowerCase()) {
                case "start":
                    System.out.println(cmd + ": motor running");
                    break;
                case "stop":
                case "pause":                                   // two labels share code
                    System.out.println(cmd + ": motor halted");
                    break;
                case "reset":
                    System.out.println(cmd + ": counters cleared");
                    // fall through on purpose
                case "init":
                    System.out.println(cmd + ": controller initialised");
                    break;
                default:
                    System.out.println(cmd + ": unknown command");
            }
        }
    }
}
// WARNING EXPECTED: javac -Xlint warns "possible fall-through into case" for the reset case.
