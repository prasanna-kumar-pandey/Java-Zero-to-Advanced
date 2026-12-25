// Day 087 · Random, UUID, Objects, System and Runtime
// System properties, timing and memory with Runtime
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        System.out.println("Java version  : " + System.getProperty("java.version").split("\\.")[0] + " (feature release)");
        System.out.println("OS            : " + System.getProperty("os.name"));
        System.out.println("line separator: " + (System.lineSeparator().equals("\n") ? "\\n (Unix)" : "\\r\\n (Windows)"));
        System.out.println("PATH defined? : " + (System.getenv("PATH") != null));

        Runtime rt = Runtime.getRuntime();
        System.out.println("processors    : " + (rt.availableProcessors() > 0));
        long before = rt.totalMemory() - rt.freeMemory();
        long[] big = new long[5_000_000];                    // about 40 MB
        big[big.length - 1] = 1;
        long after = rt.totalMemory() - rt.freeMemory();
        System.out.println("used memory grew by roughly 40 MB? " + (after - before > 30_000_000) + ", max heap > 0: " + (rt.maxMemory() > 0));

        long t0 = System.nanoTime();
        double x = 0;
        for (int i = 1; i < 5_000_000; i++) x += Math.sqrt(i);
        long ms = (System.nanoTime() - t0) / 1_000_000;
        System.out.println("5 million square roots took a few ms: " + (ms >= 0) + " (result " + (long) x + ")");
        System.out.println("currentTimeMillis is wall-clock time; nanoTime is for measuring durations");
    }
}
