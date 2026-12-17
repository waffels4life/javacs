package com.javacs.neuron;

public class NeuronExecutor {
    public static void main(String[] args) {
        double[][] inputs = {{0, 0}, {0, 1}, {1, 0}, {1, 1}};
        double[] andTargets = {0, 0, 0, 1};

        Neuron neuron = new Neuron(2, new StepFunction());
        new Trainer().train(neuron, inputs, andTargets, 0.1, 100);

        for (double[] in : inputs) {
            System.out.println(in[0] + " AND " + in[1] + " = " + neuron.output(in));
        }
    }
}
