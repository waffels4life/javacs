package com.javacs.projects.exceptionHandler;

import java.util.Objects;
import java.util.function.Predicate;

public record Rule(String name, Predicate<AppError> condition, Action action) {
    public Rule {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(condition, "condition");
        Objects.requireNonNull(action, "action");
    }

    public boolean matches(AppError error) {
        return condition.test(error);
    }
}
