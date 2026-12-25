// Day 102 · Annotations: Built-in and Custom
// Built-in annotations and what the compiler does with them
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.List;

public class Example1 {
    @FunctionalInterface
    interface Converter { double convert(double x); }

    static class OldMeter {
        @Deprecated(since = "2.0", forRemoval = true)
        double readKwh() { return 120.5; }                 // callers get a deprecation warning
        double readEnergy() { return readKwh(); }

        @Override
        public String toString() { return "OldMeter"; }    // @Override catches typos like tostring()
    }

    @SuppressWarnings({"rawtypes", "unchecked"})          // we know this legacy code is unsafe
    static List legacy() {
        List l = new ArrayList();
        l.add("mixed");
        l.add(42);
        return l;
    }

    public static void main(String[] args) throws NoSuchMethodException {
        Converter cToF = c -> c * 9 / 5 + 32;
        System.out.println("37 C = " + cToF.convert(37) + " F");
        System.out.println("energy " + new OldMeter().readEnergy() + ", legacy list " + legacy());
        Deprecated d = OldMeter.class.getDeclaredMethod("readKwh").getAnnotation(Deprecated.class);
        System.out.println("readKwh deprecated since " + d.since() + ", for removal " + d.forRemoval());
    }
}
