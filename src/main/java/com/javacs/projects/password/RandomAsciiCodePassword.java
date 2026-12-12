package com.javacs.projects.password;

import java.util.Objects;

public final class RandomAsciiCodePassword implements PasswordGenerator {

    private final PasswordConfig passwordConfig;
    public RandomAsciiCodePassword(PasswordConfig passwordConfig) {
        Objects.requireNonNull(passwordConfig);
        this.passwordConfig = passwordConfig;
    }

    public void generate() {
        validateConfiguration(passwordConfig);
    }

    private static void validateConfiguration(PasswordConfig passwordConfig) {
        if (passwordConfig == null)
            throw new RuntimeException(
                    "No configuration file injection."
            );
    }
}
