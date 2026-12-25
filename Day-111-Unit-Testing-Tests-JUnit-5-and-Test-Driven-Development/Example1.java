// Day 111 · Unit Testing: Tests, JUnit 5 and Test-Driven Development
// A mini test framework with @Test and reflection
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Test { }

final class Assert {
    private Assert() { }
    static void equal(Object expected, Object actual) {
        if (!expected.equals(actual)) throw new AssertionError("expected " + expected + " but was " + actual);
    }
    static void near(double expected, double actual, double tol) {
        if (Math.abs(expected - actual) > tol) throw new AssertionError("expected " + expected + " +/- " + tol + " but was " + actual);
    }
    static void throwsException(Class<? extends Throwable> type, Runnable code) {
        try { code.run(); } catch (Throwable t) { if (type.isInstance(t)) return; throw new AssertionError("wrong exception " + t); }
        throw new AssertionError("expected " + type.getSimpleName());
    }
}

class TariffCalculator {                                  // the code under test
    double bill(double units) {
        if (units < 0) throw new IllegalArgumentException("negative units");
        double b = Math.min(units, 100) * 3;
        if (units > 100) b += (Math.min(units, 300) - 100) * 5.5;
        if (units > 300) b += (units - 300) * 7.5;
        return b;
    }
}

class TariffCalculatorTest {
    final TariffCalculator calc = new TariffCalculator();
    @Test void zeroUnitsCostNothing() { Assert.equal(0.0, calc.bill(0)); }
    @Test void firstSlab() { Assert.equal(300.0, calc.bill(100)); }
    @Test void secondSlabBoundary() { Assert.near(300 + 200 * 5.5, calc.bill(300), 1e-9); }
    @Test void thirdSlab() { Assert.near(1400 + 50 * 7.5, calc.bill(350), 1e-9); }
    @Test void negativeRejected() { Assert.throwsException(IllegalArgumentException.class, () -> calc.bill(-1)); }
    @Test void deliberatelyWrongTest() { Assert.equal(999.0, calc.bill(10)); }     // shows what a failure looks like
}

public class Example1 {
    public static void main(String[] args) throws Exception {
        Class<?> testClass = TariffCalculatorTest.class;
        int passed = 0, failed = 0;
        Method[] methods = testClass.getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName));
        for (Method m : methods) {
            if (!m.isAnnotationPresent(Test.class)) continue;
            Object instance = testClass.getDeclaredConstructor().newInstance();     // fresh object per test
            try {
                m.invoke(instance);
                System.out.println("  PASS " + m.getName());
                passed++;
            } catch (InvocationTargetException e) {
                System.out.println("  FAIL " + m.getName() + ": " + e.getCause().getMessage());
                failed++;
            }
        }
        System.out.println(passed + " passed, " + failed + " failed");
    }
}
