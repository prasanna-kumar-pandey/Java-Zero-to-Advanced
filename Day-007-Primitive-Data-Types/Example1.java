// Day 007 · Primitive Data Types
// Sizes, ranges and default values
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static byte b; static short s; static int i; static long l;
    static float f; static double d; static char c; static boolean flag;

    public static void main(String[] args) {
        System.out.printf("byte   %2d bits  %d .. %d%n", Byte.SIZE, Byte.MIN_VALUE, Byte.MAX_VALUE);
        System.out.printf("short  %2d bits  %d .. %d%n", Short.SIZE, Short.MIN_VALUE, Short.MAX_VALUE);
        System.out.printf("int    %2d bits  %d .. %d%n", Integer.SIZE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.printf("long   %2d bits  %d .. %d%n", Long.SIZE, Long.MIN_VALUE, Long.MAX_VALUE);
        System.out.printf("float  %2d bits  max %e%n", Float.SIZE, Float.MAX_VALUE);
        System.out.printf("double %2d bits  max %e%n", Double.SIZE, Double.MAX_VALUE);
        System.out.printf("char   %2d bits  %d .. %d%n", Character.SIZE, (int) Character.MIN_VALUE, (int) Character.MAX_VALUE);
        System.out.println("defaults: " + b + " " + s + " " + i + " " + l + " " + f + " " + d + " [" + (int) c + "] " + flag);
    }
}
