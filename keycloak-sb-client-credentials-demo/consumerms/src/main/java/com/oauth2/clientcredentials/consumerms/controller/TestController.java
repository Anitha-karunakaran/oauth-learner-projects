package com.oauth2.clientcredentials.consumerms.controller;


import com.oauth2.clientcredentials.consumerms.service.ResourceServerClient;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestController {

    private final ResourceServerClient resourceServerClient;

    @GetMapping("/public")
    public Map<String, String> testPublic() {
        String response = resourceServerClient.callPublicEndpoint();
        return Map.of(
                "endpoint", "/api/public/hello",
                "response", response
        );
    }

    @GetMapping("/secured")
    public Map<String, String> testSecured() {
        String response = resourceServerClient.callSecuredEndpoint();
        return Map.of(
                "endpoint", "/api/secured/hello",
                "response", response
        );
    }

    @GetMapping("/admin")
    public Map<String, String> testAdmin() {
        String response = resourceServerClient.callAdminEndpoint();
        return Map.of(
                "endpoint", "/api/admin/data",
                "response", response
        );
    }

    @GetMapping("/all")
    public Map<String, Object> testAll() {
        Map<String, Object> results = new HashMap<>();

        results.put("public", Map.of(
                "endpoint", "/api/public/hello",
                "response", resourceServerClient.callPublicEndpoint()
        ));

        results.put("secured", Map.of(
                "endpoint", "/api/secured/hello",
                "response", resourceServerClient.callSecuredEndpoint()
        ));

        results.put("admin", Map.of(
                "endpoint", "/api/admin/data",
                "response", resourceServerClient.callAdminEndpoint()
        ));

        return results;
    }
}
