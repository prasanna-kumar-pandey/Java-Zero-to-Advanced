// Day 111 · Unit Testing: Tests, JUnit 5 and Test-Driven Development — The same tests written for JUnit 5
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
