package com.oauth2.clientcredentials.consumerms.runner;


import com.oauth2.clientcredentials.consumerms.service.ResourceServerClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class TestRunner implements CommandLineRunner {

    private final ResourceServerClient resourceServerClient;

    @Override
    public void run(String... args) {
        log.info("==============================================");
        log.info("Starting Resource Server Tests");
        log.info("==============================================");

        // Test 1: Public endpoint
        log.info("\n--- Test 1: Public Endpoint (No Auth) ---");
        String publicResponse = resourceServerClient.callPublicEndpoint();
        log.info("Response: {}", publicResponse);

        // Test 2: Secured endpoint
        log.info("\n--- Test 2: Secured Endpoint (With Token) ---");
        String securedResponse = resourceServerClient.callSecuredEndpoint();
        log.info("Response: {}", securedResponse);

        // Test 3: Admin endpoint
        log.info("\n--- Test 3: Admin Endpoint (With Token + Role) ---");
        String adminResponse = resourceServerClient.callAdminEndpoint();
        log.info("Response: {}", adminResponse);

        log.info("\n==============================================");
        log.info("Tests Complete!");
        log.info("==============================================");
    }
}
