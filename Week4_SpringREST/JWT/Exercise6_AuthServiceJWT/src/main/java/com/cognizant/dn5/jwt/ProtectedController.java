package com.cognizant.dn5.jwt;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/protected")
public class ProtectedController {

    @GetMapping
    public Map<String, String> protectedEndpoint(Authentication auth) {
        return Map.of(
            "message", "This is a protected endpoint!",
            "user", auth.getName(),
            "authorities", auth.getAuthorities().toString()
        );
    }
}
