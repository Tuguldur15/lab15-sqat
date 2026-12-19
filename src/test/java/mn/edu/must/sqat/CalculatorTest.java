package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: тэгээр үржих")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-15, calc.multiply(-3, 5));
    }

    @Test
    @DisplayName("divide: энгийн хуваалт")
    void divideNormal() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: тэг рүү таслагдах")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: 0-д хуваахад IllegalArgumentException")
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
    }

    @Test
    @DisplayName("percentOf: энгийн хувь")
    void percentOfNormal() {
        assertEquals(25.0, calc.percentOf(1, 4));
    }

    @Test
    @DisplayName("percentOf: 0-д хуваахад 0 буцаана")
    void percentOfZeroDivisorReturnsZero() {
        assertEquals(0.0, calc.percentOf(5, 0));
    }
}
