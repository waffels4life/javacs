package com.javacs.neuron;

import org.jetbrains.annotations.NotNull;

import java.util.Objects;

import java.util.Arrays;

public class Neuron {

    private final double[] weights;
    private double bias;
    private final ActivationFunction activation;

    public Neuron(int inputCount, ActivationFunction activation) {
        this(new double[inputCount], 0.0, activation);
    }

    public Neuron(double @NotNull [] weights, double bias, ActivationFunction activation) {
        this.weights = weights.clone();
        this.bias = bias;
        this.activation = Objects.requireNonNull(activation);
    }

    public double weightedSum(double[] inputs) {
        if (inputs.length != weights.length) {
            throw new IllegalArgumentException(
                    "Expected " + weights.length + " inputs but got " + inputs.length);
        }

        double sum = bias;
        for (int i = 0; i < inputs.length; i++) {
            sum += weights[i] * inputs[i];
        }
        return sum;
    }

    public double output(double[] inputs) {
        return activation.apply(weightedSum(inputs));
    }

    public void learn(double[] inputs, double target, double learningRate) {
        double error = target - output(inputs);

        for (int i = 0; i < weights.length; i++) {
            weights[i] += learningRate * error * inputs[i];
        }
        bias += learningRate * error;
    }

    @Override public String toString() {
        return "weights=" + Arrays.toString(weights) + ", bias=" + bias;
    }
}