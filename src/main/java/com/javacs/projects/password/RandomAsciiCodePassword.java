package com.javacs.projects.password;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class RandomAsciiCodePassword implements PasswordGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    private static final char[] LOWERCASE = createRange(97, 123);
    private static final char[] UPPERCASE = createRange(65, 91);
    private static final char[] NUMBERS = createRange(48, 58);

    private static final char[] SYMBOLS = (
            "!\"#$%&'()*+,-./:;<=>?@[\\]^_`{|}~"
    ).toCharArray();

    private final PasswordConfig passwordConfig;

    private String password;

    public RandomAsciiCodePassword(PasswordConfig passwordConfig) {
        this.passwordConfig = Objects.requireNonNull(passwordConfig);
    }

    @Override
    public void generate() {
        validateConfiguration(passwordConfig);

        List<Character> pool = new ArrayList<>();
        List<Character> result = new ArrayList<>();

        addCharacterSet(pool, result, LOWERCASE, true);

        addCharacterSet(
                pool, result, UPPERCASE,
                passwordConfig.isIncludeUpperCase()
        );

        addCharacterSet(
                pool, result, NUMBERS,
                passwordConfig.isIncludeNumbers()
        );

        addCharacterSet(
                pool, result, SYMBOLS,
                passwordConfig.isIncludeSymbol()
        );

        int remaining = passwordConfig.getLength() - result.size();

        for (int i = 0; i < remaining; i++) {
            result.add(pool.get(RANDOM.nextInt(pool.size())));
        }

        Collections.shuffle(result, RANDOM);

        char[] passwordHolder = new char[result.size()];

        for (int i = 0; i < result.size(); i++) {
            passwordHolder[i] = result.get(i);
        }

        this.password = new String(passwordHolder);
    }

    private static void addCharacterSet(
            List<Character> pool,
            List<Character> result,
            char[] characters,
            boolean enabled
    ) {
        if (!enabled) {
            return;
        }

        for (char character : characters) {
            pool.add(character);
        }

        result.add(characters[RANDOM.nextInt(characters.length)]);
    }

    private static char[] createRange(int start, int end) {
        char[] characters = new char[end - start];

        for (int i = 0; i < characters.length; i++) {
            characters[i] = (char) (start + i);
        }

        return characters;
    }

    public String getPassword() {
        if (password == null) {
            throw new IllegalStateException(
                    "Password has not been generated yet."
            );
        }

        return password;
    }

    private static void validateConfiguration(PasswordConfig config) {
        if (config.getLength() <= 0) {
            throw new IllegalArgumentException(
                    "Password length must be positive."
            );
        }

        int requiredCharacters = 1;

        if (config.isIncludeUpperCase()) requiredCharacters++;
        if (config.isIncludeNumbers()) requiredCharacters++;
        if (config.isIncludeSymbol()) requiredCharacters++;

        if (config.getLength() < requiredCharacters) {
            throw new IllegalArgumentException(
                    "Password length is too short for selected character sets."
            );
        }
    }
}
