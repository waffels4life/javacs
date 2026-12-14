package com.javacs.projects.exceptionHandler;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

public final class ErrorCollector {
    private final List<AppError> appErrors = new ArrayList<>();

    public void add(AppError appError) {
        Objects.requireNonNull(appError);
        appErrors.add(appError);
    }

    public void addAll(Collection<AppError> others) {
        Objects.requireNonNull(others);
        appErrors.addAll(List.copyOf(others));
    }

    public List<AppError> getAppErrors() {
        return List.copyOf(appErrors);
    }

    public boolean isEmpty() {
        return appErrors.isEmpty();
    }

    public int size() {
        return appErrors.size();
    }

    public boolean hasAtLeast(Severity severity) {
        Objects.requireNonNull(severity, "severity");
        return appErrors.stream().anyMatch(ae -> ae.severity().isAtLeast(severity));
    }
}
