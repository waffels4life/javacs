package com.javacs.projects.password;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class RandomAsciiCodePassword implements PasswordGenerator {

    private final PasswordConfig passwordConfig;

    private final List<Character> characters = new ArrayList<>();

    private String password;
    public RandomAsciiCodePassword(PasswordConfig passwordConfig) {
        Objects.requireNonNull(passwordConfig);
        this.passwordConfig = passwordConfig;
    }

    public void generate() {
        validateConfiguration(passwordConfig);
    }

    private void generateArray() {
        for (int i = 97; i < 121; i++)
            characters.add((char) i);

        if (passwordConfig.isIncludeUpperCase()) generateUppercaseCharacters();
        if (passwordConfig.isIncludeNumbers()) generateNumberCharacters();
        if (passwordConfig.isIncludeSymbol()) generateSymbolCharacters();

        int length = passwordConfig.getLength();
        char[] passwordHolder = new char[length];
        SecureRandom secureRandom = new SecureRandom();

        for (int i = 0; i <= length; i++) {
            int randomIndex = secureRandom.nextInt(length);
            passwordHolder[i] = characters.get(randomIndex);
        }

        this.password = new String(passwordHolder);
    }

    private void generateUppercaseCharacters() {
        for (int i = 65; i < 91; i++)
            characters.add((char) i);
    }

    private void generateNumberCharacters() {
        for (int i = 48; i < 58; i++)
            characters.add((char) i);
    }
    private void generateSymbolCharacters() {
        for (int i = 33; i < 48; i++)
            characters.add((char) i);

        for (int i = 58; i < 65; i++)
            characters.add((char) i);

        for (int i = 91; i < 97; i++)
            characters.add((char) i);

        for (int i = 123; i < 127; i++)
            characters.add((char) i);
    }

    public String getPassword() {
        return password == null ? "null" : password;
    }

    private static void validateConfiguration(PasswordConfig passwordConfig) {
        if (passwordConfig == null)
            throw new RuntimeException(
                    "No configuration file injection."
            );
    }
}
