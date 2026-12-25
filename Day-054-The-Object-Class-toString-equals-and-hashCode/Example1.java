// Day 054 · The Object Class: toString, equals and hashCode
// Overriding toString, equals and hashCode correctly
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Point {
    private final int x, y;
    Point(int x, int y) { this.x = x; this.y = y; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Point p)) return false;
        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() { return Objects.hash(x, y); }

    @Override
    public String toString() { return "(" + x + ", " + y + ")"; }
}

class RawPoint {                                    // no overrides
    final int x, y;
    RawPoint(int x, int y) { this.x = x; this.y = y; }
}

public class Example1 {
    public static void main(String[] args) {
        Point a = new Point(3, 4), b = new Point(3, 4);
        System.out.println("Point: a == b " + (a == b) + ", a.equals(b) " + a.equals(b) + ", hashes " + (a.hashCode() == b.hashCode()) + ", " + a);
        Set<Point> set = new HashSet<>(Set.of(a));
        System.out.println("set contains (3,4)? " + set.contains(new Point(3, 4)));

        RawPoint r1 = new RawPoint(3, 4), r2 = new RawPoint(3, 4);
        System.out.println("RawPoint: equals " + r1.equals(r2) + ", toString " + r1.toString().replaceAll("@.*", "@<hash>"));
    }
}
