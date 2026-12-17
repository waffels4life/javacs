package com.javacs.neuron;

public class StepFunction implements ActivationFunction {

    @Override public double apply(double x) {
        return x >= 0 ? 1.0 : 0.0;
    }
}
