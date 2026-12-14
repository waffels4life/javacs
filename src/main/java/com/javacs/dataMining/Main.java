package com.javacs.dataMining;

import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {
        List<Sample> dataset = CsvReader.read(Path.of("src/main/java/com/javacs/dataMining/iris.csv"));

        System.out.println("Samples: " + dataset.size());
        System.out.println("Features per sample: " + dataset.getFirst().features().length);
        System.out.println("First label: " + dataset.getFirst().label());
    }
}
