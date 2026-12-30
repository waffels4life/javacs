package com.javacs.regex;

import java.util.Objects;
import java.util.regex.Pattern;

public final class JRegex {
    private static boolean areMatch(String[] strings) {
        Objects.requireNonNull(strings);

        if (strings.length % 2 != 0) {
            throw new IllegalArgumentException("Expected pairs of [pattern, subject]");
        }
        for (int i = 0; i < strings.length; i += 2) {
            if (!Pattern.compile(strings[i]).matcher(strings[i + 1]).matches()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(areMatch(new String[]{"ab", "ab", "cb"}));
    }
}
