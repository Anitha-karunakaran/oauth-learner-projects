package com.oauth2.clientcredentials.consumerms.service;

// ============================================
// 4. ResourceServerClient.java (Service)
// ============================================

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResourceServerClient {

    private final WebClient webClient;

    @Value("${resource-server.base-url}")
    private String baseUrl;

    public String callPublicEndpoint() {
        log.info("Calling public endpoint...");
        try {
            return webClient.get()
                    .uri(baseUrl + "/api/public/hello")
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
        } catch (WebClientResponseException e) {
            log.error("Error calling public endpoint: {}", e.getMessage());
            return "Error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString();
        }
    }

    public String callSecuredEndpoint() {
        log.info("Calling secured endpoint with OAuth2 token...");
        try {
            return webClient.get()
                    .uri(baseUrl + "/api/secured/hello")
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
        } catch (WebClientResponseException e) {
            log.error("Error calling secured endpoint: {}", e.getMessage());
            return "Error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString();
        }
    }

    public String callAdminEndpoint() {
        log.info("Calling admin endpoint with OAuth2 token...");
        try {
            return webClient.get()
                    .uri(baseUrl + "/api/admin/data")
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
        } catch (WebClientResponseException e) {
            log.error("Error calling admin endpoint: {}", e.getMessage());
            return "Error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString();
        }
    }
}