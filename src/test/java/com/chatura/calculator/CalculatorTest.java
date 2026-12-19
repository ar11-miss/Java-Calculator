package com.chatura.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    void testAddition() {
        assertEquals(10, calc.add(5, 5));
    }

    @Test
    void testSubtraction() {
        assertEquals(5, calc.subtract(10, 5));
    }

    @Test
    void testMultiplication() {
        assertEquals(20, calc.multiply(4, 5));
    }

    @Test
    void testDivision() {
        assertEquals(2.0, calc.divide(10, 5));
    }

    @Test
    void testModulus() {
        assertEquals(1, calc.modulus(10, 3));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> calc.divide(10, 0));
    }
}
