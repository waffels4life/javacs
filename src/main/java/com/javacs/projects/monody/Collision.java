package com.javacs.projects.monody;

public final class Collision {

    private double probability(int spaceSize, int inputCount) {
        if (spaceSize <= 0
                || inputCount < 0
                || inputCount > spaceSize)
            throw new IllegalArgumentException(
                    "Invalid arguments."
            );

        double noCollisionProbability = 1.0;

        for (int i = 0; i < inputCount; i++)
            noCollisionProbability *= (double) (spaceSize - i) / spaceSize;

        return 1.0 - noCollisionProbability;
    }
}

