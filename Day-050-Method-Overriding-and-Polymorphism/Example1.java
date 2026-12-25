// Day 050 · Method Overriding and Polymorphism
// Dynamic method dispatch: one loop, many behaviours
// Run: java Example1.java        (or: javac Example1.java && java Example1)
class Load {
    protected final String name;
    protected final double ratedKw;

    Load(String name, double ratedKw) { this.name = name; this.ratedKw = ratedKw; }

    double powerAt(double hour) { return ratedKw; }              // constant by default

    String kind() { return "constant"; }
}

class LightingLoad extends Load {
    LightingLoad(String n, double kw) { super(n, kw); }
    @Override double powerAt(double hour) { return hour >= 18 || hour < 6 ? ratedKw : 0.1 * ratedKw; }
    @Override String kind() { return "lighting"; }
}

class MotorLoad extends Load {
    MotorLoad(String n, double kw) { super(n, kw); }
    @Override double powerAt(double hour) { return hour >= 9 && hour < 17 ? ratedKw / 0.88 : 0; }  // efficiency 88%
    @Override String kind() { return "motor"; }
}

class SolarCharger extends Load {
    SolarCharger(String n, double kw) { super(n, kw); }
    @Override double powerAt(double hour) { return hour >= 7 && hour <= 17 ? -ratedKw * Math.sin(Math.PI * (hour - 7) / 10) : 0; }
    @Override String kind() { return "generation"; }
}

public class Example1 {
    public static void main(String[] args) {
        Load[] loads = {new Load("Server room", 4), new LightingLoad("Street lights", 6),
                        new MotorLoad("Workshop lathe", 7.5), new SolarCharger("Rooftop PV", 10)};
        for (int hour : new int[] {3, 12, 20}) {
            double total = 0;
            StringBuilder sb = new StringBuilder();
            for (Load l : loads) {                       // l.powerAt picks the right override at run time
                double p = l.powerAt(hour);
                total += p;
                sb.append(String.format("%s(%s)=%.1f  ", l.name, l.kind(), p));
            }
            System.out.printf("%02d:00 net %.2f kW | %s%n", hour, total, sb);
        }
    }
}
