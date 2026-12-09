package com.javacs.debug;

import com.javacs.concurrency.JThreads;

import java.util.Arrays;

public final class Debugging {
    private static void debugArray(int size) {
        int[] array = new int[size];

        for (int i = 0; i < size; i++) array[i] = i + 1;

        int temp;

        for (int i = 0; i < 256; i++) {
            for (int j = 0; j < size / 2; j++) {
                temp = array[j];
                array[j] = array[size - 1 - j];
                array[size - 1 - j] = ++temp;
            }
        }

        System.out.println(Arrays.toString(array));
    }

    private static void muchBetterArray(int size, int startingNumber) {
        if (size <= 0) return;
        int[] array = new int[size];

        for (int i = 0; i < size; i++)
            array[i] = startingNumber + i;
    }

    public static void main(String[] args) {
        Debugging.debugArray(4);
        Debugging.muchBetterArray(10, 128);
    }
}
