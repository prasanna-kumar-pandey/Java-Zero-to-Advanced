// Day 074 · Iterator, ListIterator and ConcurrentModificationException
// A custom Iterable: a range with a step
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.Iterator;
import java.util.NoSuchElementException;

class Range implements Iterable<Double> {
    private final double start, end, step;
    Range(double start, double end, double step) { this.start = start; this.end = end; this.step = step; }

    @Override
    public Iterator<Double> iterator() {
        return new Iterator<>() {
            private int i = 0;
            public boolean hasNext() { return start + i * step <= end + 1e-9; }
            public Double next() {
                if (!hasNext()) throw new NoSuchElementException();
                return start + step * i++;
            }
        };
    }
}

public class Example3 {
    public static void main(String[] args) {
        for (double pf : new Range(0.7, 1.0, 0.05))
            System.out.printf("pf %.2f -> current for 10 kW at 230 V = %.2f A%n", pf, 10_000 / (230 * pf));
    }
}
