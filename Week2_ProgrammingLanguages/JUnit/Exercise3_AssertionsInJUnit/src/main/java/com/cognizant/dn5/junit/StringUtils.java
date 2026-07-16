package com.cognizant.dn5.junit;

public class StringUtils {
    public static String reverse(String s) {
        if (s == null) throw new IllegalArgumentException("Input cannot be null");
        return new StringBuilder(s).reverse().toString();
    }

    public static boolean isPalindrome(String s) {
        if (s == null) return false;
        String cleaned = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        return cleaned.equals(new StringBuilder(cleaned).reverse().toString());
    }

    public static int countWords(String sentence) {
        if (sentence == null || sentence.isBlank()) return 0;
        return sentence.trim().split("\\s+").length;
    }
}
