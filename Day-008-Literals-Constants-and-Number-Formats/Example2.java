// Day 008 · Literals, Constants and Number Formats
// Constants with final and static final
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    static final double SPEED_OF_LIGHT = 299_792_458;      // m/s
    static final double PLANCK = 6.626_070_15e-34;          // J s
    static final int GRID_FREQUENCY_HZ = 50;

    public static void main(String[] args) {
        final double wavelength = 550e-9;                   // green light, 550 nm
        double energy = PLANCK * SPEED_OF_LIGHT / wavelength;
        System.out.printf("Energy of a 550 nm photon = %.3e J%n", energy);
        System.out.printf("Period of the %d Hz grid = %.1f ms%n", GRID_FREQUENCY_HZ, 1000.0 / GRID_FREQUENCY_HZ);
        // wavelength = 600e-9;   compile error: cannot assign a value to final variable

        final List<String> phases = new ArrayList<>();
        phases.add("R"); phases.add("Y"); phases.add("B");   // allowed: the LIST changes, the reference doesn't
        System.out.println("phases: " + phases);
        // phases = new ArrayList<>();   compile error
    }
}
