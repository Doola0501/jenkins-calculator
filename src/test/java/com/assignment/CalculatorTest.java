package com.assignment;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Unit Tests")
public class CalculatorTest {

    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    // ── add() ──────────────────────────────────────────────────────────────

    @Test
    @DisplayName("add: two positive numbers")
    void testAddPositive() {
        assertEquals(8, calc.add(3, 5));
    }

    @Test
    @DisplayName("add: two negative numbers")
    void testAddNegative() {
        assertEquals(-6, calc.add(-2, -4));
    }

    @Test
    @DisplayName("add: positive and negative")
    void testAddMixed() {
        assertEquals(7, calc.add(10, -3));
    }

    @Test
    @DisplayName("add: both zeros")
    void testAddZeros() {
        assertEquals(0, calc.add(0, 0));
    }

    // ── subtract() ─────────────────────────────────────────────────────────

    @Test
    @DisplayName("subtract: positive numbers")
    void testSubtractPositive() {
        assertEquals(6, calc.subtract(10, 4));
    }

    @Test
    @DisplayName("subtract: result is negative")
    void testSubtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("subtract: same numbers give zero")
    void testSubtractSame() {
        assertEquals(0, calc.subtract(5, 5));
    }

    @Test
    @DisplayName("subtract: subtract zero")
    void testSubtractZero() {
        assertEquals(9, calc.subtract(9, 0));
    }

    // ── multiply() ─────────────────────────────────────────────────────────

    @Test
    @DisplayName("multiply: two positive numbers")
    void testMultiplyPositive() {
        assertEquals(12, calc.multiply(4, 3));
    }

    @Test
    @DisplayName("multiply: by zero")
    void testMultiplyByZero() {
        assertEquals(0, calc.multiply(99, 0));
    }

    @Test
    @DisplayName("multiply: two negatives give positive")
    void testMultiplyBothNegative() {
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("multiply: positive and negative")
    void testMultiplyMixed() {
        assertEquals(-10, calc.multiply(5, -2));
    }

    // ── divide() ───────────────────────────────────────────────────────────

    @Test
    @DisplayName("divide: even division")
    void testDivideEven() {
        assertEquals(5.0, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: result is a decimal")
    void testDivideDecimal() {
        assertEquals(3.5, calc.divide(7, 2), 0.0001);
    }

    @Test
    @DisplayName("divide: zero numerator")
    void testDivideZeroNumerator() {
        assertEquals(0.0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("divide: by zero throws ArithmeticException")
    void testDivideByZero() {
        ArithmeticException ex = assertThrows(
            ArithmeticException.class,
            () -> calc.divide(5, 0)
        );
        assertTrue(ex.getMessage().toLowerCase().contains("zero"));
    }

    // ── power() ────────────────────────────────────────────────────────────

    @Test
    @DisplayName("power: positive exponent")
    void testPowerPositive() {
        assertEquals(1024, calc.power(2, 10));
    }

    @Test
    @DisplayName("power: exponent zero gives 1")
    void testPowerZeroExp() {
        assertEquals(1, calc.power(99, 0));
    }

    @Test
    @DisplayName("power: exponent one returns base")
    void testPowerOneExp() {
        assertEquals(7, calc.power(7, 1));
    }

    @Test
    @DisplayName("power: negative exponent throws IllegalArgumentException")
    void testPowerNegativeExp() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calc.power(2, -1)
        );
    }

    // ── modulo() ───────────────────────────────────────────────────────────

    @Test
    @DisplayName("modulo: basic remainder")
    void testModuloBasic() {
        assertEquals(1, calc.modulo(10, 3));
    }

    @Test
    @DisplayName("modulo: no remainder")
    void testModuloNoRemainder() {
        assertEquals(0, calc.modulo(8, 4));
    }

    @Test
    @DisplayName("modulo: by zero throws ArithmeticException")
    void testModuloByZero() {
        assertThrows(
            ArithmeticException.class,
            () -> calc.modulo(5, 0)
        );
    }
}
