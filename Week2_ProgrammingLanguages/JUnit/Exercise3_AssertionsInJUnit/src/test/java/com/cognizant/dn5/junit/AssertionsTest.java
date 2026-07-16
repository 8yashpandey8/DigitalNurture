package com.cognizant.dn5.junit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("JUnit 5 Assertions Demo")
class AssertionsTest {

    // assertEquals
    @Test
    void assertEquals_reverseString() {
        assertEquals("olleH", StringUtils.reverse("Hello"));
    }

    // assertNotEquals
    @Test
    void assertNotEquals_reverseOfNonPalindrome() {
        assertNotEquals("Hello", StringUtils.reverse("Hello"));
    }

    // assertTrue / assertFalse
    @Test
    void assertTrue_radarIsPalindrome() {
        assertTrue(StringUtils.isPalindrome("radar"));
    }

    @Test
    void assertFalse_helloIsNotPalindrome() {
        assertFalse(StringUtils.isPalindrome("Hello"));
    }

    // assertNull / assertNotNull
    @Test
    void assertNotNull_reverseReturnsValue() {
        assertNotNull(StringUtils.reverse("test"));
    }

    // assertThrows
    @Test
    void assertThrows_reverseNullThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> StringUtils.reverse(null));
    }

    // assertAll – groups multiple assertions
    @Test
    void assertAll_wordCount() {
        assertAll("word count assertions",
            () -> assertEquals(3, StringUtils.countWords("one two three")),
            () -> assertEquals(0, StringUtils.countWords("")),
            () -> assertEquals(0, StringUtils.countWords(null)),
            () -> assertEquals(1, StringUtils.countWords("   word   "))
        );
    }

    // assertInstanceOf
    @Test
    void assertInstanceOf_reverseReturnsString() {
        Object result = StringUtils.reverse("test");
        assertInstanceOf(String.class, result);
    }
}
