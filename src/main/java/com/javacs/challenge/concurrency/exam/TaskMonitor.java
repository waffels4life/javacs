package com.javacs.challenge.concurrency.exam;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class TaskMonitor {
    private final Map<String, Integer> results = new ConcurrentHashMap<>();
    private final Object lock = new Object();
    private int done = 0;
    private volatile boolean finished = false;
    private final Thread reporter;

    public TaskMonitor() {
        reporter = new Thread(this::report, "reporter");
        reporter.setDaemon(true);
        reporter.start();
    }

    private void report() {
        while (!finished) {
            int current;
            synchronized (lock) {
                current = done;
            }
            System.out.println("done = " + current);
            try {
                Thread.sleep(100);
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public void submit(String name, int value) {
        if (results.putIfAbsent(name, value) == null)
            synchronized (lock) {
                done++;
            }
    }

    public void finish() {
        finished = true;
        reporter.interrupt();
        try {
            reporter.join();
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public int getDone() {
        synchronized (lock) {
            return done;
        }
    }

    public Map<String, Integer> getResults() {
        return results;
    }

    public static void main(String[] args) throws InterruptedException {
        TaskMonitor monitor = new TaskMonitor();
        List<Thread> submitters = new ArrayList<>();

        for (int t = 0; t < 4; t++) {
            Thread s = new Thread(() -> {
                for (int i = 0; i < 1000; i++) {
                    monitor.submit("task-" + i, i);
                }
            });
            submitters.add(s);
            s.start();
        }

        // wait for all submitters to finish BEFORE reporting
        for (Thread s : submitters) {
            s.join();
        }

        monitor.finish();
        System.out.println("done = " + monitor.getDone());
        System.out.println("size = " + monitor.getResults().size());
    }
}