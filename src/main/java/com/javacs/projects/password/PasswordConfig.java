package com.javacs.projects.password;

import java.util.Objects;

public final class PasswordConfig {

    private final int length;
    private final boolean includeUpperCase;
    private final boolean includeNumbers;
    private final boolean includeSymbol;

    private PasswordConfig(int length,
                           boolean includeUppercase,
                           boolean includeNumbers,
                           boolean includeSymbol) {

        this.length = length;
        this.includeUpperCase = includeUppercase;
        this.includeNumbers = includeNumbers;
        this.includeSymbol = includeSymbol;
    }

    public int getLength() {
        return length;
    }

    public boolean isIncludeUpperCase() {
        return includeUpperCase;
    }

    public boolean isIncludeNumbers() {
        return includeNumbers;
    }

    public boolean isIncludeSymbol() {
        return includeSymbol;
    }

    public static class Builder {
        private int length;
        private boolean includeUpperCase;
        private boolean includeNumbers;
        private boolean includeSymbol;

        public Builder length(int length) {
            this.length = length;
            return this;
        }

        public Builder uppercase(boolean includeUpperCase) {
            this.includeUpperCase = includeUpperCase;
            return this;
        }

        public Builder numbers(boolean includeNumbers) {
            this.includeNumbers = includeNumbers;
            return this;
        }

        public Builder symbol(boolean includeSymbol) {
            this.includeSymbol = includeSymbol;
            return this;
        }

        public PasswordConfig build() {
            return new PasswordConfig(
                    length,
                    includeUpperCase,
                    includeNumbers,
                    includeSymbol
            );
        }
    }
}
