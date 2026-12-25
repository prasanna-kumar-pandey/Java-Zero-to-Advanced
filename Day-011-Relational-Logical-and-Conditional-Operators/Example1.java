// Day 011 · Relational, Logical and Conditional Operators
// Comparing primitives and comparing Strings correctly
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        int a = 10, b = 20;
        System.out.println("a < b: " + (a < b) + ", a == b: " + (a == b) + ", a != b: " + (a != b));

        String s1 = "java";
        String s2 = "java";                       // same literal: same object from the string pool
        String s3 = new String("java");           // a NEW object with the same text
        System.out.println("s1 == s2      : " + (s1 == s2));
        System.out.println("s1 == s3      : " + (s1 == s3) + "  <- different objects!");
        System.out.println("s1.equals(s3) : " + s1.equals(s3) + "  <- compare contents with equals");
        System.out.println("\"JAVA\".equalsIgnoreCase(s1): " + "JAVA".equalsIgnoreCase(s1));
    }
}
