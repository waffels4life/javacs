package com.javacs.projects.exceptionHandler;

import java.util.Objects;

public record Decision(AppError error, Action action, String reason) {
    public Decision {
        Objects.requireNonNull(error, "error");
        Objects.requireNonNull(action, "action");
        Objects.requireNonNull(reason, "reason");
    }
}
