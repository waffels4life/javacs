package com.javacs.random;

import java.util.Random;

/**
 * PRNG: Internal State
 * Stateful Random Number Generator
 * Linear Congruential Generator (LCG)
 * Deterministic Behavior
 * Uniform Distribution
 */
public class JRandom {
    private JRandom() {}

    private static boolean randomInitSeed(int seed) {
        Random random1 = new Random(seed);
        Random random2 = new Random(seed);

        int a = random1.nextInt();
        int b = random2.nextInt();

        return a == b;
    }

    private static void randomInitSeedForLoop(int seed) {
        Random random1 = new Random(seed);
        Random random2 = new Random(seed);

        for (int i = 0; i < 5; i++)
            System.out.println(
                    random1.nextInt(20) + " | " + random2.nextInt(20)
            );
    }

    private static void randomStreams() {
        Random random = new Random();

        random.ints(10, 1, 7)
                .forEach(System.out::println);

        random.ints()
                .limit(10)
                .forEach(System.out::println);
    }

    private static byte[] fillByteArray(byte[] array) {
        Random random = new Random();
        random.nextBytes(array);

        return array.clone();
    }

    public static void main(String[] args) {

    }
}
