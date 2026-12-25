// Day 112 · Build Tools: Maven, Gradle, JAR Files and Javadoc
// Javadoc comments and reading a JAR manifest
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;

/**
 * Utility methods for electrical calculations.
 *
 * <p>Generate HTML documentation with {@code javadoc -d docs Example3.java}.</p>
 *
 * @author Prasanna Kumar Pandey
 * @version 1.0
 */
public class Example1 {
    /**
     * Calculates three-phase active power.
     *
     * @param lineVoltage line-to-line voltage in volts, must be positive
     * @param lineCurrent line current in amperes
     * @param powerFactor power factor between 0 and 1
     * @return active power in kilowatts
     * @throws IllegalArgumentException if the power factor is outside [0, 1]
     */
    public static double threePhaseKw(double lineVoltage, double lineCurrent, double powerFactor) {
        if (powerFactor < 0 || powerFactor > 1) throw new IllegalArgumentException("power factor must be in [0, 1]");
        return Math.sqrt(3) * lineVoltage * lineCurrent * powerFactor / 1000;
    }

    public static void main(String[] args) throws IOException {
        System.out.printf("415 V, 50 A, pf 0.9 -> %.2f kW%n", threePhaseKw(415, 50, 0.9));

        Manifest mf = new Manifest();                                  // build a JAR in memory
        mf.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION, "1.0");
        mf.getMainAttributes().put(Attributes.Name.MAIN_CLASS, "in.prasanna.grid.App");
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (JarOutputStream jar = new JarOutputStream(bytes, mf)) {
            jar.putNextEntry(new JarEntry("in/prasanna/grid/App.class"));
            jar.write(new byte[] {(byte) 0xCA, (byte) 0xFE, (byte) 0xBA, (byte) 0xBE});
            jar.closeEntry();
        }
        try (JarInputStream in = new JarInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            System.out.println("MAIN_CLASS attribute in the manifest: " + in.getManifest().getMainAttributes().getValue(Attributes.Name.MAIN_CLASS));
            System.out.println("first entry: " + in.getNextJarEntry().getName());
        }
        System.out.println("A JAR is a zip file: its first bytes are 'PK' -> " + (bytes.toByteArray()[0] == 'P' && bytes.toByteArray()[1] == 'K'));
    }
}
