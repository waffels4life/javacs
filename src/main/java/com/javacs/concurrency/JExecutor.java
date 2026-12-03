package com.javacs.concurrency;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.Executor;

public class JExecutor implements Executor {
    /**
     * Executor is an interface that represent an object that executes
     * the provided task.
     */
    @Override public void execute(@NotNull Runnable command) {
        command.run();
    }

    public static void main(String[] args) {
        JExecutor jExecutor = new JExecutor();
        jExecutor.execute(() -> System.out.println("hey"));
    }
}
