// Day 116 · Interview II: Core Java Theory Questions
// String immutability, intern and why char[] for passwords
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Arrays;

public class Example2 {
    public static void main(String[] args) {
        String a = "power";
        String b = a;
        a = a + "grid";
        System.out.println("b still refers to the old object: " + b + " | a = " + a);

        String built = new StringBuilder("po").append("wer").toString();
        System.out.println("built == \"power\": " + (built == "power".intern() ? "same" : "different") + ", after intern(): " + (built.intern() == "power"));

        char[] password = {'s', 'e', 'c', 'r', 'e', 't'};
        System.out.println("using password of length " + password.length);
        Arrays.fill(password, '\0');                             // we can wipe it; a String would stay in memory
        System.out.println("wiped: " + Arrays.toString(password).replace("\u0000", "_"));

        System.out.println("hash of \"power\" is cached after first use: " + ("power".hashCode() == "power".hashCode()));
    }
}
