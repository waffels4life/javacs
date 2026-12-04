package com.javacs.projects.monody;

public final class BirthdayParadox {
    public int calculateParadox(int spaceSize, int inputCount) {
        double pairs = (double) inputCount * (inputCount - 1) / 2;
        return (int) (pairs * 100) / spaceSize;
    }

    private int percentageToValue(int spaceSize,double collisionRate) {
        // spaceSize -> 100%
        // x         -> collisionRate
        double value = (collisionRate * spaceSize) / 100;
        return (int) Math.sqrt((2 * value) + 1);
    }

    public static void main(String[] args) {
        BirthdayParadox birthdayParadox = new BirthdayParadox();
        System.out.println(birthdayParadox.calculateParadox(365, 23));
        System.out.println(birthdayParadox.percentageToValue(365, 50));
    }
}
