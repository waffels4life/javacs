package com.javacs.dataMining;

import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public record Sample(double[] features, String label) {

    public Sample {
        features = features.clone();
    }

    @Override public double[] features() {
        return features.clone();
    }

    @Override public boolean equals(Object o) {
        return o instanceof Sample other
                && Arrays.equals(features, other.features)
                && label.equals(other.label);
    }

    @Override public int hashCode() {
        return 31 * Arrays.hashCode(features) + label.hashCode();
    }

    @Override public @NotNull String toString() {
        return "Sample" + Arrays.toString(features) + " -> " + label;
    }
}
