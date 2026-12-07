package com.javacs.random;

import java.util.Random;

public class JRandom {
    private static boolean randomInitSeed(int seed) {
        Random random1 = new Random(seed);
        Random random2 = new Random(seed);

        int a = random1.nextInt();
        int b = random2.nextInt();

        return a == b;
    }

    public static void main(String[] args) {

    }
}
