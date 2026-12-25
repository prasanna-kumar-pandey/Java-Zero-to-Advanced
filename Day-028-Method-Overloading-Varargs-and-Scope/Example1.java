// Day 028 · Method Overloading, Varargs and Scope
// Overloaded area methods and overload resolution
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static double area(double radius)            { return Math.PI * radius * radius; }
    static int area(int side)                     { return side * side; }
    static int area(int length, int width)        { return length * width; }
    static double area(double a, double b, double c) {      // triangle, Heron's formula
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    static void show(long x)    { System.out.println("long version: " + x); }
    static void show(Integer x) { System.out.println("Integer version: " + x); }
    static void show(int... x)  { System.out.println("varargs version, " + x.length + " values"); }

    public static void main(String[] args) {
        System.out.println("square 4      = " + area(4));
        System.out.println("rectangle 4x6 = " + area(4, 6));
        System.out.printf("circle r=2.0  = %.3f%n", area(2.0));
        System.out.printf("triangle 3-4-5 = %.1f%n", area(3.0, 4.0, 5.0));

        show(5);          // int -> long (widening) wins over boxing and varargs
        show(5, 6);       // only varargs fits
    }
}
