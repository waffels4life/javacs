package com.javacs.projects.password;

public record PasswordConfig(int length,
                             boolean includeUpperCase,
                             boolean includeNumbers,
                             boolean includeSymbol) {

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
