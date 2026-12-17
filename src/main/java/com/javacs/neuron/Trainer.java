package com.javacs.neuron;

public class Trainer {

    public void train(Neuron neuron,
                      double[][] inputs,
                      double[] targets,
                      double learningRate,
                      int maxEpochs) {

        for (int epoch = 1; epoch <= maxEpochs; epoch++) {
            int mistakes = 0;

            for (int i = 0; i < inputs.length; i++) {
                if (neuron.output(inputs[i]) != targets[i]) {
                    mistakes++;
                }
                neuron.learn(inputs[i], targets[i], learningRate);
            }

            System.out.println(
                    "Epoch " + epoch + " | mistakes: " + mistakes + " | " + neuron
            );

            if (mistakes == 0) {
                System.out.println("Learned!");
                return;
            }
        }
        System.out.println("Did not learn within " + maxEpochs + " epochs");
    }
}
