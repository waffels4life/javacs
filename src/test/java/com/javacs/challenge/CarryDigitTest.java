package com.javacs.challenge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarryDigitTest {

    @Test void shouldCalculateDigitAndCarry() {
        CarryDigit carry = new CarryDigit();

        assertEquals(7, carry.calculate(9, 8));
        assertEquals(1, carry.getCarry());

        assertEquals(6, carry.calculate(3, 2));
        assertEquals(0, carry.getCarry());
    }

    @Test void shouldPreserveStateAfterInvalidInput() {
        CarryDigit carry = new CarryDigit();

        carry.calculate(9, 8);

        assertThrows(
                IllegalArgumentException.class,
                () -> carry.calculate(15, 3)
        );

        assertEquals(1, carry.getCarry());
    }

    @Test void shouldResetState() {
        CarryDigit carry = new CarryDigit();

        carry.calculate(9, 8);
        carry.reset();

        assertEquals(0, carry.getCarry());
        assertFalse(carry.hasCarry());
    }
}

