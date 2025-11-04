package com.andresmelo.inventory_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;


@Configuration
public class WebClientConfig {

    @Value("${api.products.url}")
    private String baseUrl;

    @Value("${api.products.key}")
    private String apiKey;

    private final int TIMEOUT_MS = 3000;

    @Bean
    public WebClient productWebClient() {
        return WebClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("X-API-Key", apiKey)
                .defaultHeader("Accept", "application/vnd.api+json")
                .build();
    }

    @Bean
    public Integer productClientTimeout() {
        return TIMEOUT_MS;
    }
}