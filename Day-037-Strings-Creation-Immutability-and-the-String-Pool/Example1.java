// Day 037 · Strings: Creation, Immutability and the String Pool
// == vs equals and the String Pool
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        String a = "Kurukshetra";
        String b = "Kurukshetra";
        String c = new String("Kurukshetra");
        String d = c.intern();
        String e = "Kuru" + "kshetra";                 // compile-time constant -> pooled
        String part = "Kuru";
        String f = part + "kshetra";                   // built at run time -> new object

        System.out.println("a == b       : " + (a == b));
        System.out.println("a == c       : " + (a == c));
        System.out.println("a.equals(c)  : " + a.equals(c));
        System.out.println("a == d       : " + (a == d) + "  (intern returns the pooled copy)");
        System.out.println("a == e       : " + (a == e));
        System.out.println("a == f       : " + (a == f) + ", a.equals(f): " + a.equals(f));
        System.out.println("equalsIgnoreCase: " + "JAVA".equalsIgnoreCase("java"));
    }
}
