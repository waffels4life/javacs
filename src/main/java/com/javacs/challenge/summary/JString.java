package com.javacs.challenge.summary;

import java.util.Objects;

public final class JString {
    private JString() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Returns true if the string reads the same in both directions.
     * Comparison is case-sensitive and counts every character,
     * including spaces and symbols.
     *
     * @throws NullPointerException if string is null
     */
    public static boolean isPalindrome(String string) {
        Objects.requireNonNull(string, "String cannot be null");
        if (string.isBlank()) {
            throw new IllegalArgumentException("String cannot be empty.");
        }
        char[] chars = string.toCharArray();
        for (int i = 0; i < string.length() / 2; i++) {
            if ((int) chars[i] != (int) chars[string.length() - 1 - i]) {
                return false;
            }
        }
        return true;
    }
}
