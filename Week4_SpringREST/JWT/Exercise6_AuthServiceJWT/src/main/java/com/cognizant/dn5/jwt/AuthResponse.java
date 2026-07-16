package com.cognizant.dn5.jwt;

public record AuthResponse(String token, String username, long expiresIn) {}
