# Day 111 · Unit Testing: Tests, JUnit 5 and Test-Driven Development

_Advanced Java_

## Why test?
Tests prove code works, catch regressions when you change it, document behaviour, and make refactoring safe. A **unit test** checks one small unit (a method/class) in isolation; integration tests check parts together.

## JUnit 5 (the standard)
```java
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test void addsNumbers() { assertEquals(5, new Calculator().add(2, 3)); }
    @Test void divideByZero() { assertThrows(ArithmeticException.class, () -> new Calculator().divide(1, 0)); }
}
```
Also: `@BeforeEach`, `@AfterEach`, `@ParameterizedTest` + `@ValueSource/@CsvSource`, `@DisplayName`, `@Disabled`, `assertAll`, `assertTimeout`. Mocks with **Mockito** (`mock`, `when(...).thenReturn(...)`, `verify`). Coverage with **JaCoCo**. Run with `mvn test` or `gradle test`.

## Good tests: FIRST
**F**ast, **I**ndependent, **R**epeatable, **S**elf-validating, **T**imely. Structure: **Arrange – Act – Assert**. Test edge cases: empty, zero, negative, null, maximum, boundaries.

## TDD cycle
**Red** (write a failing test) → **Green** (simplest code that passes) → **Refactor**.

This day builds a mini test runner with annotations and reflection so the tests run without any library, and shows the same tests in JUnit 5.

## Examples

### Example 1: A mini test framework with @Test and reflection  ([`Example1.java`](Example1.java))

```java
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
```

### The same tests written for JUnit 5  ([`TariffCalculatorTest.java`](TariffCalculatorTest.java))

```java
// Run with Maven or Gradle (JUnit 5 on the test classpath): mvn test
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TariffCalculatorTest {
    private TariffCalculator calc;

    @BeforeEach
    void setUp() { calc = new TariffCalculator(); }          // runs before every test

    @Test
    @DisplayName("0 units cost nothing")
    void zeroUnits() { assertEquals(0.0, calc.bill(0)); }

    @ParameterizedTest(name = "{0} units -> Rs {1}")
    @CsvSource({"50, 150", "100, 300", "300, 1400", "350, 1775"})
    void slabs(double units, double expected) { assertEquals(expected, calc.bill(units), 1e-9); }

    @Test
    void negativeUnitsAreRejected() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> calc.bill(-5));
        assertEquals("negative units", e.getMessage());
    }

    @Test
    void severalChecksTogether() {
        assertAll(() -> assertEquals(3.0, calc.bill(1)), () -> assertEquals(305.5, calc.bill(101)));
    }
}
```

### Example 2: Test-driven development: building a password validator test-first  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    // Step 3 (refactor): the final implementation that makes every test below pass
    static List<String> problems(String pw) {
        List<String> p = new ArrayList<>();
        if (pw == null || pw.length() < 8) p.add("at least 8 characters");
        if (pw != null && pw.chars().noneMatch(Character::isDigit)) p.add("a digit");
        if (pw != null && pw.chars().noneMatch(Character::isUpperCase)) p.add("an uppercase letter");
        if (pw != null && pw.chars().allMatch(Character::isLetterOrDigit)) p.add("a symbol");
        return p;
    }

    static int run = 0, failures = 0;

    static void check(String name, boolean condition) {          // tiny assertion helper
        run++;
        if (!condition) { failures++; System.out.println("  FAIL " + name); }
    }

    public static void main(String[] args) {
        // Step 1 (red): these tests were written before problems() existed
        check("null is invalid", !problems(null).isEmpty());
        check("short password", problems("Ab1!").contains("at least 8 characters"));
        check("needs a digit", problems("Abcdefg!").contains("a digit"));
        check("needs uppercase", problems("abcdefg1!").contains("an uppercase letter"));
        check("needs symbol", problems("Abcdefg1").contains("a symbol"));
        check("strong password passes", problems("Grid@2026").isEmpty());
        check("problems are all reported", problems("abc").size() == 4);
        // Step 2 (green): code was added until all of them passed
        System.out.println(run + " tests run, " + failures + " failures");
        System.out.println("problems for 'hello': " + problems("hello"));
    }
}
```

## Practice

1. Write tests for a `isLeapYear` method covering 1900, 2000, 2024 and 2023.
2. Add `@BeforeEach` and `@AfterEach` support to the mini framework.
3. Set up a Maven project with JUnit 5 and run `mvn test`.
4. Write the tests first for a `reverseWords` method, then implement it.

---

[⬅ Day 110](../Day-110-Design-Patterns-II-Structural-and-Behavioural-Patterns/README.md) · [🏠 Home](../README.md) · [Day 112 ➡](../Day-112-Build-Tools-Maven-Gradle-JAR-Files-and-Javadoc/README.md)
