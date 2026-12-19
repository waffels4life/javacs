package com.javacs.books.DSAJava.Unit1;

public final class Unit1 {
    public static boolean isMultiple(long n, long m) {
        return m != 0 && n % m == 0;
    }

    public static boolean isEven(int i) {
        /*
         * In binary representation:
         *      - Every even number ends in 0.
         *      - Every odd number ends in 1.
         * The expression i & 1 checks the least significant bit (rightmost bit).
         */
        return (i & 1) == 0;
    }

    public static int previousSum(int n) {
        return n * (n + 1) / 2;
    }

    public static int previousOddSum(int n) {
        int sum = 0;

        for (int i = n; i > 0; i--) {
            if (i % 2 != 0) sum += i;
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println(previousSum(6));
    }
}
