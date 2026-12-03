package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
                "application", "PayTrack",
                "message", "PayTrack API is running!"
        );
    }

    @GetMapping("/api/profile")
    public Map<String, String> profile(
            org.springframework.security.core.Authentication authentication) {

        return Map.of(
                "email", authentication.getName(),
                "message", "Login successful!"
        );
    }
}