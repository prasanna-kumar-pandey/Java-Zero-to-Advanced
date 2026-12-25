// Day 114 · Modern Java Features Tour (Java 8 to 21) and JShell
// Things JShell is great for, shown as a normal program
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.stream.IntStream;

public class Example3 {
    public static void main(String[] args) {
        System.out.println("""
                Try these in jshell (type 'jshell' in a terminal):
                  jshell> 0.1 + 0.2
                  jshell> "Java".repeat(3)
                  jshell> var list = java.util.List.of(5, 2, 8)
                  jshell> list.stream().sorted().toList()
                  jshell> int sq(int x) { return x * x; }
                  jshell> sq(12)
                  jshell> /vars      /methods      /exit
                Results of those lines:""");
        System.out.println("  " + (0.1 + 0.2));
        System.out.println("  " + "Java".repeat(3));
        System.out.println("  " + java.util.List.of(5, 2, 8).stream().sorted().toList());
        System.out.println("  " + IntStream.of(12).map(x -> x * x).sum());
        System.out.println("Java 11+ can also run a single file directly: java Example3.java");
    }
}
