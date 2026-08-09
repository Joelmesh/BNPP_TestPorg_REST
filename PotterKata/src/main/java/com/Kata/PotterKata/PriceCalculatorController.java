package com.Kata.PotterKata;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
// import com.Kata.PotterKata.BasketRequest;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/checkout")
public class PriceCalculatorController {

     private final PriceCalculatorService priceCalculatorService;

    // Constructor injection for dependencies
    public PriceCalculatorController(PriceCalculatorService priceCalculatorService) {
        this.priceCalculatorService = priceCalculatorService;
    }

    @PostMapping("/price")
    public ResponseEntity<Map<String, Object>> calculateBasketPrice(@RequestBody BasketRequest request) {
        // Fallback safety layer for missing arrays
        if (request == null || request.getBookIds() == null) {
            return ResponseEntity.badRequest().body(Map.of(
                "error", "The request body or bookIds array cannot be null."
            ));
        }

        // Call the service logic we optimized
        double price = priceCalculatorService.calculatePrice(request.getBookIds());

        // Construct standard descriptive JSON output map
        Map<String, Object> response = Map.of(
            "totalPrice", price,
            "currency", "EUR",
            "status", "SUCCESS"
        );

        return ResponseEntity.ok(response);
    }

}
