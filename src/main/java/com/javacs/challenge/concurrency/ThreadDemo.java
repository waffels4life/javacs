package com.javacs.challenge.concurrency;

public final class ThreadDemo {
    private static final long TICK_MS = 200;
    private static final long RUN_MS = 1000;

    private static final class Counter implements Runnable {
        @Override
        public void run() {
            int i = 0;
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println(i++);
                try {
                    Thread.sleep(TICK_MS);
                }
                catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // restore flag
                    return;                             // stop cleanly
                }
            }
        }
    }

    public void doWork() throws InterruptedException {
        Thread thread = new Thread(new Counter(), "counter-thread");
        System.out.println(thread.getState());      // NEW
        thread.start();
        try {
            Thread.sleep(RUN_MS);
            System.out.println(thread.getState());  // TIMED_WAITING
            thread.interrupt();
            thread.join();
            System.out.println(thread.getState());  // TERMINATED
        }
        catch (InterruptedException e) {
            thread.interrupt();                     // do not leave worker running
            throw e;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        new ThreadDemo().doWork();
    }
}