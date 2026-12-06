package com.javacs.challenge.concurrency;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/*
 * 1. volatile : visibility only, still loses updates
 * 2. plain int: no visibility, no atomicity, fastest and WRONG
 * 3. synchronized / AtomicInteger: correct; atomic is faster than lock
 */
public final class VolatileCounterDemo {

    private static volatile int counterWithVolatile = 0;
    private static int counter = 0;

    private static final AtomicInteger atomicInteger = new AtomicInteger(0);

    private static final Lock lock = new ReentrantLock();
    public static void incrementWithReentrantLock() {
        lock.lock();
        try {
            counterWithVolatile++;
        }
        finally {
            lock.unlock();
        }
    }

    public static synchronized void incrementWithSynchronized() {
        counterWithVolatile++;
    }

    public static void main(String[] args) {
        long start = System.nanoTime();

        Runnable runnable = () -> {
            for (int i = 0; i < 100_000; i++)
                counter++;
        };

        Thread thread1 = new Thread(runnable, "thread1");
        Thread thread2 = new Thread(runnable, "thread2");

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }

        System.out.println(counter);
        System.out.println(atomicInteger.get());
        System.out.println(System.nanoTime() - start);
    }
}
