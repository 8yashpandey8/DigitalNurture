package com.dn.junit;
public class StringUtils {
    public boolean isPalindrome(String text) {
        if (text == null) return false;
        String clean = text.replaceAll("\\s+", "").toLowerCase();
        return clean.equals(new StringBuilder(clean).reverse().toString());
    }
}
