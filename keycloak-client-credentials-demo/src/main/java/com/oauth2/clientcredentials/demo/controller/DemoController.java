package com.oauth2.clientcredentials.demo.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/public/hello")
    public Map<String, String> publicEndpoint() {
        return Map.of("message", "This is a public endpoint - no authentication required");
    }

    @GetMapping("/secured/hello")
    public Map<String, Object> securedEndpoint(Authentication authentication) {
        return Map.of(
                "message", "This is a secured endpoint",
                "user", authentication.getName(),
                "authorities", authentication.getAuthorities()
        );
    }

    @GetMapping("/admin/data")
    @PreAuthorize("hasRole('app-access')")
    public Map<String, String> adminEndpoint() {
        return Map.of("message", "This endpoint requires app-access role. And you have the access");
    }

    @GetMapping("/debug")
    public Object debug(Authentication auth) {
        return auth.getAuthorities();
    }
}
