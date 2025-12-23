package com.example.book;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PricingClient {

    private final RestTemplate restTemplate;

    @Value("${pricing.service.url}")
    private String pricingServiceUrl;

    public PricingClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @CircuitBreaker(name = "pricing", fallbackMethod = "getPriceFallback")
    @Retry(name = "pricing")
    public Double getPrice(Long bookId) {
        String url = pricingServiceUrl + "/price/" + bookId;
        PriceResponse response = restTemplate.getForObject(url, PriceResponse.class);
        return response != null ? response.price() : null;
    }

    public Double getPriceFallback(Long bookId, Exception ex) {
        // Fallback pricing strategy (e.g., return cached or default price)
        return 99.99; // Default fallback price
    }

    record PriceResponse(Long bookId, Double price) {
    }
}
