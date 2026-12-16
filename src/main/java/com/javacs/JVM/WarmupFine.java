package com.javacs.JVM;

public class WarmupFine {

    static long work(int n) {
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) ((i % 7) * (i % 13) + Math.sqrt(i));
        }
        return sum;
    }

    public static void main(String[] args) {
        long sink = 0;

        for (int batch = 1; batch <= 60; batch++) {
            long start = System.nanoTime();

            for (int k = 0; k < 5; k++) {
                sink += work(10_000);
            }

            long micros = (System.nanoTime() - start) / 1_000;
            System.out.println("Batch " + batch + ": " + micros + " us");
        }

        System.out.println("Sink: " + sink);
    }
}
