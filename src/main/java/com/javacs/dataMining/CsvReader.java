package com.javacs.dataMining;

import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public static @NotNull List<Sample> read(Path path) throws IOException {
        List<Sample> dataset = new ArrayList<>();

        for (String line : Files.readAllLines(path)) {
            String[] parts = line.split(",");

            double[] features = new double[parts.length - 1];
            for (int i = 0; i < features.length; i++) {
                features[i] = Double.parseDouble(parts[i].trim());
            }

            String label = parts[parts.length - 1].trim();
            dataset.add(new Sample(features, label));
        }

        return dataset;
    }
}
