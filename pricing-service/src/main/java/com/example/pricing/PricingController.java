package com.example.pricing;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class PricingController {

    private final Random random = new Random();

    @GetMapping("/price/{id}")
    public Price getPrice(@PathVariable Long id) throws InterruptedException {
        // Simulate potential failure or delay (30% chance)
        /*if (random.nextInt(100) < 30) {
           throw new RuntimeException("Pricing service failure simulation");
        }*/
        // Keep it simple for now, maybe just consistent
        return new Price(id, 10.0 * id);
    }
    
    // Add a separate endpoint for unstable behavior if needed for resilience testing
    @GetMapping("/price/unstable/{id}")
    public Price getUnstablePrice(@PathVariable Long id) {
         if (random.nextInt(100) < 30) {
           throw new RuntimeException("Pricing service failure simulation");
        }
        return new Price(id, 10.0 * id);
    }

    record Price(Long bookId, Double price) {}
}
