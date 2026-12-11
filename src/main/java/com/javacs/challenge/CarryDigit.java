package com.javacs.challenge;


public final class CarryDigit {
    private int carry;
    public CarryDigit() {
        this.carry = 0;
    }
    public int calculate(int first, int second) {
        validateDigit(first);
        validateDigit(second);

        int sum = first + second + carry;
        carry = sum / 10;

        return sum % 10;
    }

    public int getCarry() {
        return carry;
    }

    public boolean hasCarry() {
        return carry != 0;
    }

    public void reset() {
        carry = 0;
    }

    private void validateDigit(int digit) {
        if (digit < 0 || digit > 9) {
            throw new IllegalArgumentException(
                    "Digit must be between 0 and 9."
            );
        }
    }
}
