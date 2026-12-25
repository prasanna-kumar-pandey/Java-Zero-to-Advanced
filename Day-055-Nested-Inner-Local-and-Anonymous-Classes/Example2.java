// Day 055 · Nested, Inner, Local and Anonymous Classes
// Local and anonymous classes
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Arrays;
import java.util.Comparator;

public class Example2 {
    interface Alarm { void raise(String msg); }

    public static void main(String[] args) {
        String site = "Substation-3";                      // effectively final, used by both classes below

        class Reading {                                    // local class
            final String tag; final double value;
            Reading(String t, double v) { tag = t; value = v; }
            @Override public String toString() { return site + ":" + tag + "=" + value; }
        }

        Reading[] r = {new Reading("T1", 71.5), new Reading("T2", 64.0), new Reading("T3", 88.2)};

        Arrays.sort(r, new Comparator<Reading>() {         // anonymous class implementing Comparator
            @Override public int compare(Reading a, Reading b) { return Double.compare(b.value, a.value); }
        });
        System.out.println(Arrays.toString(r));

        Alarm alarm = new Alarm() {                        // anonymous class with its own state
            private int raised = 0;
            @Override public void raise(String msg) { System.out.println("ALARM #" + (++raised) + " " + msg); }
        };
        for (Reading x : r) if (x.value > 70) alarm.raise(x + " above 70 C");
    }
}
