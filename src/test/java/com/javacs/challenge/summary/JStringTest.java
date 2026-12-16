package com.javacs.challenge.summary;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JStringTest {

    @Test
    void shouldReturnTrueForPalindromeStrings() {
        List<String> words = List.of(
                "madam", "asddsa", "zzz", "polop", "moom", "1", "121", "123$$%$$321"
        );
        for (String word : words) {
            assertTrue(JString.isPalindrome(word));
        }
    }

    @Test
    void shouldReturnFalseForNonPalindromeStrings() {
        List<String> words = List.of(
                "java", "arsam", "Oreo", "pc", "123456"
        );
        for (String word : words) {
            assertFalse(JString.isPalindrome(word));
        }
    }

    @Test
    void shouldRejectNullValues() {
        assertThrows(
                NullPointerException.class,
                () -> JString.isPalindrome(null)
        );
    }

    @Test
    void shouldRejectBlankEmptyValues() {
        assertThrows(
                IllegalArgumentException.class,
                () -> JString.isPalindrome(" ")
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> JString.isPalindrome("")
        );
    }
}
