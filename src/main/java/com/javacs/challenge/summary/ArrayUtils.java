package com.javacs.challenge.summary;

import java.util.Arrays;
import java.util.Objects;

public final class ArrayUtils {
    private static int findMax(int[] array) {
        Objects.requireNonNull(array);
        if (array.length == 0) {
            throw new IllegalArgumentException("array is empty");
        }
        int max = array[0];

        for (int number : array) {
            if (max < number) max = number;
        }

        return max;
    }

    private static int findMin(int[] array) {
        Objects.requireNonNull(array);
        if (array.length == 0) {
            throw new IllegalArgumentException("array is empty");
        }
        int min = array[0];

        for (int number : array) {
            if (min > number) min = number;
        }

        return min;
    }

    private static double findAverage(int[] array) {
        Objects.requireNonNull(array);
        if (array.length == 0) {
            throw new IllegalArgumentException("array is empty");
        }

        long total = 0;
        for (int number : array) {
            total += number;
        }

        return (double) total / array.length;
    }

    public static boolean isPrime(int n) {
        if (n == 2) {
            return true;
        }
        if (n < 2 || n % 2 == 0) {
            return false;
        }
        for (int i = 3, limit = (int) Math.sqrt(n); i <= limit; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    private static int[] reverse(int[] array) {
        Objects.requireNonNull(array);
        if (array.length == 0) return array;

        int temp;
        for (int i = 0; i < array.length / 2; i++) {
            temp = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = temp;
        }

        return array;
    }

    public static void main(String[] args) {
        int[] testArr = new int[] {1,2,3,4,5,6,7};

        System.out.println(findMax(testArr));
        System.out.println(findMin(testArr));
        System.out.println(findAverage(testArr));
        System.out.println(Arrays.toString(reverse(testArr)));

        int x = 5;
        int y = x++ + ++x;
        System.out.println(x + " " + y);
    }
}
