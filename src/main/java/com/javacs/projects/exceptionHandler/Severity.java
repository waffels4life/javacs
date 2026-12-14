package com.javacs.projects.exceptionHandler;

public enum Severity {
    INFO, WARNING, ERROR, CRITICAL;

    public boolean isAtLeast(Severity other) {
        return this.compareTo(other) >= 0;
    }
}
