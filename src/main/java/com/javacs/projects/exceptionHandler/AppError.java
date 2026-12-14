package com.javacs.projects.exceptionHandler;

import java.time.Instant;
import java.util.Objects;

public record AppError(
        String code,
        String message,
        Severity severity,
        Category category,
        String source,
        Throwable cause,
        Instant occurredAt
) {
    public AppError {
        Objects.requireNonNull(code, "code");
        Objects.requireNonNull(message, "message");
        Objects.requireNonNull(severity, "severity");
        Objects.requireNonNull(category, "category");
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(occurredAt, "occurredAt");
        // cause is allowed to be null
    }

    public static AppError of(String code, String message,
                              Severity severity, Category category,
                              String source) {
        return new AppError(code, message, severity, category,
                source, null, Instant.now());
    }
}
