package com.javacs.neuron;

@FunctionalInterface
public interface ActivationFunction {
    double apply(double x);
}
