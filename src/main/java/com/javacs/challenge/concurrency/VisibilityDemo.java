package com.javacs.challenge.concurrency;

public class VisibilityDemo {
    private static volatile boolean running = true;   // plain field

    public static void main(String[] args) throws InterruptedException {
        Thread reader = new Thread(() -> {
            while (running) {}              // spins on the flag
            System.out.println("reader stopped");
        });
        reader.start();

        Thread.sleep(1000);
        running = false;                     // writer sets the flag
        System.out.println("flag set to false");
        reader.join();
    }
}
