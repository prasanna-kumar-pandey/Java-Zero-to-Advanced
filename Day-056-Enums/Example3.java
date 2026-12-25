// Day 056 · Enums
// EnumMap and EnumSet
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;

enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

public class Example3 {
    public static void main(String[] args) {
        Map<Day, Double> energy = new EnumMap<>(Day.class);
        double[] kwh = {42.1, 39.8, 44.6, 41.0, 38.2, 21.5, 18.9};
        for (Day d : Day.values()) energy.put(d, kwh[d.ordinal()]);
        System.out.println("EnumMap (always in enum order): " + energy);

        EnumSet<Day> weekend = EnumSet.of(Day.SAT, Day.SUN);
        EnumSet<Day> weekdays = EnumSet.complementOf(weekend);
        EnumSet<Day> midweek = EnumSet.range(Day.TUE, Day.THU);
        double weekdayTotal = 0;
        for (Day d : weekdays) weekdayTotal += energy.get(d);
        System.out.println("weekdays " + weekdays + " total " + String.format("%.1f", weekdayTotal) + " kWh");
        System.out.println("midweek " + midweek + ", is SAT a weekend? " + weekend.contains(Day.SAT));
    }
}
