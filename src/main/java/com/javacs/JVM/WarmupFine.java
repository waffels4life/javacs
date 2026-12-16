package com.javacs.JVM;

public class WarmupDemo {

    static long work(int n) {
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) ((i % 7) * (i % 13) + Math.sqrt(i));
        }
        return sum;
    }

    public static void main(String[] args) {
        long sink = 0;

        for (int round = 1; round <= 30; round++) {
            long start = System.nanoTime();

            for (int k = 0; k < 200; k++) {
                sink += work(10_000);
            }

            long elapsedMs = (System.nanoTime() - start) / 1_000_000;
            System.out.println("Round " + round + ": " + elapsedMs + " ms");
        }

        // Print the result so the JVM cannot remove the work as dead code
        System.out.println("Sink: " + sink);
    }
}
