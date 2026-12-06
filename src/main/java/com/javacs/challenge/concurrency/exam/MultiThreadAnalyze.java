package com.javacs.challenge.concurrency.exam;

import java.security.SecureRandom;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public final class MultiThreadAnalyze {

    private final int[] array;

    public MultiThreadAnalyze(int arraySize) {
        if (arraySize <= 0)
            throw new IllegalArgumentException(
                    "Array size must be a positive number but it was: " + arraySize
            );

        this.array = new int[arraySize];

        SecureRandom secureRandom = new SecureRandom();
        for (int i = 0; i < arraySize; i++)
            this.array[i] = secureRandom.nextInt(100);
    }

    private long evens() {
        return Arrays.stream(this.array)
                .filter(number -> number % 2 == 0)
                .count();
    }

    private long odds() {
        return Arrays.stream(this.array)
                .filter(number -> number % 2 != 0)
                .count();
    }

    private long tens() {
        return Arrays.stream(this.array)
                .filter(n -> n % 10 == 0)
                .count();
    }

    public static void main(String[] args) throws InterruptedException {
        MultiThreadAnalyze analyzer = new MultiThreadAnalyze(256);

        long[] results = new long[3];

        try (ExecutorService executor = Executors.newFixedThreadPool(3)) {
            Future<Long> f1 = executor.submit(analyzer::evens);
            Future<Long> f2 = executor.submit(analyzer::odds);
            Future<Long> f3 = executor.submit(analyzer::tens);

            try {
                results[0] = f1.get();
                results[1] = f2.get();
                results[2] = f3.get();
            }
            catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.printf("Evens: %d%nOdds: %d%nTens: %d%n",
                results[0], results[1], results[2]);

        System.out.println("Sum check: " + (results[0] + results[1]));
    }
}
