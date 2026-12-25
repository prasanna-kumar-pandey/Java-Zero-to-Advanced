// Day 047 · Encapsulation and Access Modifiers
// Validation in setters and a computed read-only property
// Run: java Example2.java        (or: javac Example2.java && java Example2)
class Battery {
    private final double capacityAh;
    private double chargeAh;
    private double temperatureC = 25;

    Battery(double capacityAh) { this.capacityAh = capacityAh; }

    public double getStateOfCharge() { return 100 * chargeAh / capacityAh; }    // computed, no field

    public void setTemperatureC(double t) {
        if (t < -20 || t > 60) throw new IllegalArgumentException("temperature out of safe range: " + t);
        temperatureC = t;
    }

    public double getTemperatureC() { return temperatureC; }

    public void charge(double ah) { chargeAh = Math.min(capacityAh, chargeAh + ah); }

    public double discharge(double ah) {
        double given = Math.min(ah, chargeAh);
        chargeAh -= given;
        return given;
    }
}

public class Example2 {
    public static void main(String[] args) {
        Battery b = new Battery(150);
        b.charge(120);
        System.out.printf("SoC %.1f%%%n", b.getStateOfCharge());
        System.out.println("asked 200 Ah, got " + b.discharge(200) + " Ah, SoC now " + b.getStateOfCharge() + "%");
        b.charge(500);
        System.out.println("overcharge is clipped: SoC " + b.getStateOfCharge() + "%");
        b.setTemperatureC(41.5);
        System.out.println("temperature " + b.getTemperatureC());
        try { b.setTemperatureC(85); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
