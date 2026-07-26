package com.dn.junit;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {
    private final StringUtils utils = new StringUtils();

    @ParameterizedTest
    @ValueSource(strings = {"racecar", "radar", "level", "madam"})
    void testIsPalindrome(String word) {
        assertTrue(utils.isPalindrome(word));
    }

    @ParameterizedTest
    @ValueSource(strings = {"hello", "world", "java"})
    void testIsNotPalindrome(String word) {
        assertFalse(utils.isPalindrome(word));
    }
}
