package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    @Test
    void addTwoNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void subtractTwoNumbers() {
        assertEquals(2, calc.subtract(5, 3));
    }

    @Test
    void multiplyPositiveZeroAndNegative() {
        assertEquals(12, calc.multiply(3, 4));
        assertEquals(0, calc.multiply(5, 0));
        assertEquals(-15, calc.multiply(-3, 5));
        assertEquals(15, calc.multiply(-3, -5));
    }

    @Test
    void divideNormalTruncatingAndByZero() {
        assertEquals(5, calc.divide(10, 2));
        assertEquals(-3, calc.divide(-7, 2));
        assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
    }
}
