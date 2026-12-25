// Day 057 · Records (Java 16)
// Record patterns: deconstructing records (Java 21)
// Run: java Example3.java        (or: javac Example3.java && java Example3)
record Point(double x, double y) { }
record Line(Point from, Point to) { }
record Circle(Point center, double radius) { }

public class Example3 {
    static String describe(Object shape) {
        return switch (shape) {
            case Circle(Point(var x, var y), double r) when r == 0 -> "a dot at (" + x + ", " + y + ")";
            case Circle(Point c, double r) -> String.format("circle at %s, area %.2f", c, Math.PI * r * r);
            case Line(Point(var x1, var y1), Point(var x2, var y2)) -> String.format("line of length %.2f", Math.hypot(x2 - x1, y2 - y1));
            case Point p -> "just a point " + p;
            default -> "unknown";
        };
    }

    public static void main(String[] args) {
        Object[] shapes = {new Circle(new Point(1, 1), 2), new Circle(new Point(4, 5), 0), new Line(new Point(0, 0), new Point(3, 4)), new Point(7, 8), "text"};
        for (Object s : shapes) System.out.println(describe(s));
        Object o = new Point(2, 3);
        if (o instanceof Point(double x, double y)) System.out.println("instanceof pattern: x + y = " + (x + y));
    }
}
