// Day 053 · The final Keyword and Effectively Final
// final methods and final classes
// Run: java Example2.java        (or: javac Example2.java && java Example2)
class SafetyController {
    final boolean tripRequired(double currentA, double ratedA) {    // subclasses must not weaken this
        return currentA > 1.25 * ratedA;
    }

    String name() { return "basic"; }
}

class SmartController extends SafetyController {
    @Override String name() { return "smart"; }
    // boolean tripRequired(double c, double r) { return false; }   error: overridden method is final
}

final class FirmwareVersion {                       // nobody can subclass it
    private final int major, minor;
    FirmwareVersion(int major, int minor) { this.major = major; this.minor = minor; }
    @Override public String toString() { return major + "." + minor; }
}
// class Hacked extends FirmwareVersion { }   error: cannot inherit from final FirmwareVersion

public class Example2 {
    public static void main(String[] args) {
        SafetyController c = new SmartController();
        System.out.println(c.name() + " controller, trip at 70 A on 50 A rating? " + c.tripRequired(70, 50));
        System.out.println("firmware " + new FirmwareVersion(3, 2) + ", String is final? "
                + java.lang.reflect.Modifier.isFinal(String.class.getModifiers()));
    }
}
