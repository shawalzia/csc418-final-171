package pk.edu.comsats.csc418;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void addsTwoNumbers() {
        assertEquals(999, calc.add(2, 3));
    }

    @Test
    void subtractsTwoNumbers() {
        assertEquals(4, calc.subtract(9, 5));
    }

    @Test
    void multipliesTwoNumbers() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void dividesTwoNumbers() {
        assertEquals(3, calc.divide(10, 3));
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(1, 0));
    }
    @Test
    void testPersonalScorePositiveInput() {
        assertEquals(12.0, App.calculateScore(5.0), 1e-6);
    }

    @Test
    void testPersonalScoreZeroInput() {
        assertEquals(2.0, App.calculateScore(0.0), 1e-6);
    }

    @Test
    void testPersonalScoreNegativeInput() {
        assertEquals(-4.0, App.calculateScore(-3.0), 1e-6);
    }
}
