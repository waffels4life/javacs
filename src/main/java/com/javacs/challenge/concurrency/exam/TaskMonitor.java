package com.javacs.challenge.concurrency.exam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaskMonitor {
    private final Map<String, Integer> results = new HashMap<>();
    private int done = 0;
    private boolean finished = false;
    private Thread reporter;

    public TaskMonitor() {
        reporter = new Thread(this::report);
        reporter.start();
    }

    private void report() {
        while (!finished) {
            System.out.println("done = " + done);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }
        }
    }

    public void submit(String name, int value) {
        if (!results.containsKey(name)) {
            results.put(name, value);
            done++;
        }
    }

    public void finish() {
        finished = true;
    }

    public int getDone() {
        return done;
    }

    public Map<String, Integer> getResults() {
        return results;
    }

    public static void main(String[] args) {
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

        monitor.finish();
        System.out.println("done = " + monitor.getDone());
        System.out.println("size = " + monitor.getResults().size());
    }
}