package com.javacs.challenge.concurrency.exam;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.LongAdder;

/**
 * Counts increments from several worker threads for a fixed time.
 *
 * <p>Design notes (bugs fixed from the buggy version):
 * <ul>
 *   <li><b>join before reading:</b> the result is read only after every worker
 *       is joined, so the value is final and visible (join gives happens-before).</li>
 *   <li><b>cleanup in finally:</b> workers are interrupted even if the main
 *       thread is interrupted, so no worker is left running.</li>
 *   <li><b>interrupt as stop signal:</b> no extra stop flag; the interrupt flag
 *       is enough and is the standard way to stop a thread.</li>
 *   <li><b>LongAdder + long:</b> faster than AtomicInteger under contention
 *       and no int overflow.</li>
 *   <li><b>honest contract:</b> {@code main} declares
 *       {@code throws InterruptedException} instead of hiding it in a
 *       RuntimeException.</li>
 *   <li><b>named constants and thread names:</b> no magic numbers, and
 *       workers are easy to find in a thread dump.</li>
 * </ul>
 *
 * <p>Known limitation: workers spin without waiting (busy waiting) and use
 * 100% CPU. Acceptable for this exercise, not for real work.
 */
public final class CounterApp {
    private static final int WORKER_COUNT = 4;
    private static final long RUN_MS = 1000;

    private final LongAdder processed = new LongAdder();

    private void work() {
        while (!Thread.currentThread().isInterrupted())
            processed.increment();
    }

    public long getProcessed() {
        return processed.sum();
    }

    public static void main(String[] args) throws InterruptedException {
        CounterApp app = new CounterApp();
        List<Thread> workers = new ArrayList<>();

        for (int i = 0; i < WORKER_COUNT; i++) {
            Thread t = new Thread(app::work, "worker-" + i);
            workers.add(t);
            t.start();
        }

        try {
            Thread.sleep(RUN_MS);
        }
        finally {
            workers.forEach(Thread::interrupt);   // stop even if main is interrupted
            for (Thread t : workers)
                t.join();                         // wait: result is now final
        }

        System.out.println("processed = " + app.getProcessed());
        System.out.println("workers alive: "
                + workers.stream().filter(Thread::isAlive).count());
    }
}