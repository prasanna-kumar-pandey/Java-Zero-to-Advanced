// Day 109 · Design Patterns I: Creational Patterns
// Singleton: eager, lazy holder and enum versions
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static final class AppConfig {                              // lazy, thread-safe holder idiom
        private AppConfig() { System.out.println("  AppConfig created once"); }
        private static class Holder { static final AppConfig INSTANCE = new AppConfig(); }
        static AppConfig get() { return Holder.INSTANCE; }
        String tariffFile() { return "tariffs-2026.csv"; }
    }

    enum IdGenerator {                                          // enum singleton: simplest and safest
        INSTANCE;
        private int next = 1000;
        synchronized String nextId(String prefix) { return prefix + "-" + next++; }
    }

    public static void main(String[] args) {
        System.out.println("before first use");
        AppConfig a = AppConfig.get(), b = AppConfig.get();
        System.out.println("same instance: " + (a == b) + ", file " + a.tariffFile());
        System.out.println(IdGenerator.INSTANCE.nextId("BILL") + ", " + IdGenerator.INSTANCE.nextId("BILL") + ", " + IdGenerator.INSTANCE.nextId("METER"));
        System.out.println("Runtime is a JDK singleton: " + (Runtime.getRuntime() == Runtime.getRuntime()));
    }
}
