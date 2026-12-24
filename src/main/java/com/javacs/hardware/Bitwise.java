package com.javacs.hardware;

public final class Bitwise {

    public static void main(String[] args) {
        byte reg = 0b00001001;
        reg |= (1 << 2);        // Turn ON bit 2
        reg &= ~(1 << 3);       // Turn OFF bit 3
        reg ^= (1 << 0);        // Toggle bit 0
        int bit = (reg >> 2) & 1;

        System.out.println(Integer.toBinaryString(reg));
        System.out.println("Bit 2: " + bit);
    }
}
