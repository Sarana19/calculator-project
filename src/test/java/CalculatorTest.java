import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    void testAdd() {
        assertEquals(15, calc.add(10, 5));
    }

    @Test
    void testSubtract() {
        assertEquals(5, calc.subtract(10, 5));
    }

    @Test
    void testMultiply() {
        assertEquals(50, calc.multiply(10, 5));
    }

    @Test
    void testDivide() {
        assertEquals(2, calc.divide(10, 5));
    }

    @Test
    void testDivideByZero() {
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> calc.divide(10, 0)
        );

        assertEquals("Cannot divide by zero.", exception.getMessage());
    }

    @Test
    void testModulo() {
        assertEquals(1, calc.modulo(10, 3));
    }

    @Test
    void testAbsolute() {
        assertEquals(7, calc.absolute(-7));
    }

    @Test
    void testPower() {
        assertEquals(256, calc.power(2, 8));
    }

    @Test
    void testSquareRoot() {
        assertEquals(5, calc.squareRoot(25));
    }

    @Test
    void testNegativeSquareRoot() {
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> calc.squareRoot(-25)
        );

        assertEquals(
                "Cannot calculate square root of negative number.",
                exception.getMessage()
        );
    }
}