// Day 049 · Inheritance and super
// Hierarchical inheritance: different children of one parent
// Run: java Example2.java        (or: javac Example2.java && java Example2)
class Shape {
    protected final String color;

    Shape(String color) { this.color = color; }

    double area() { return 0; }

    @Override
    public String toString() { return String.format("%-10s %-6s area %8.2f", getClass().getSimpleName(), color, area()); }
}

class Circle extends Shape {
    private final double r;
    Circle(String color, double r) { super(color); this.r = r; }
    @Override double area() { return Math.PI * r * r; }
}

class Rectangle extends Shape {
    protected final double w, h;
    Rectangle(String color, double w, double h) { super(color); this.w = w; this.h = h; }
    @Override double area() { return w * h; }
}

class Square extends Rectangle {                      // multilevel: Shape -> Rectangle -> Square
    Square(String color, double side) { super(color, side, side); }
}

public class Example2 {
    public static void main(String[] args) {
        Shape[] shapes = {new Circle("red", 2), new Rectangle("blue", 3, 4.5), new Square("green", 5)};
        double total = 0;
        for (Shape s : shapes) { System.out.println(s); total += s.area(); }
        System.out.printf("total area %.2f%n", total);
        System.out.println("Square is a Rectangle? " + (shapes[2] instanceof Rectangle) + ", superclass: " + Square.class.getSuperclass().getSimpleName());
    }
}
