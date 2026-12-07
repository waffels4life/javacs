package com.javacs.challenge;

import java.util.Random;

public final class RandomDice {

    private static final int[] surface = new int[6];

    public static void main(String[] args) {

        Random random = new Random();

        int totalRolls = 1_000_000;

        for (int i = 0; i < totalRolls; i++) {
            int number = random.nextInt(1, 7);
            surface[number - 1]++;
        }

        for (int i = 0; i < surface.length; i++) {
            double percentage = (double) surface[i] / totalRolls * 100;

            System.out.printf("%d : %d (%.4f%%)%n",
                    i + 1, surface[i], percentage);
        }
    }
}
