package com.Kata.PotterKata;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;



public class PriceCalculatorControllerTest {
   private final PriceCalculatorService service = new PriceCalculatorService();

    @Test
    void testAllPricingScenarios() {
        // 1. Core Lifecycle & Bounds
        verifyPrice(Collections.emptyList(), 0.0);
        verifyPrice(null, 0.0);

        // 2. Simple Linear Items (No Discounts)
        verifyPrice(List.of(1, 1, 1), 150.0);

        // 3. Simple Discount Bundles
        verifyPrice(List.of(0, 1), 95.0);          // 2 books: 5% off
        verifyPrice(List.of(0, 1, 2, 3, 4), 187.5); // 5 books: 25% off

        // 4. Imbalanced Quantities
        verifyPrice(List.of(0, 0, 0, 0, 0, 1), 295.0); // 1 set of 2 + 4 singles

        // 5. The Problem Statement Edge Cases (5 + 3 split optimization)
        verifyPrice(List.of(0, 0, 1, 1, 2, 2, 3, 4), 320.0); // One (5,3) -> Two sets of 4
        verifyPrice(List.of(0,0,0,0, 1,1,1,1, 2,2,2,2, 3,3, 4,4), 640.0); // Two (5,3) -> Four sets of 4
    }

    
    private void verifyPrice(List<Integer> basket, double expectedPrice) {
        assertEquals(expectedPrice, service.calculatePrice(basket));
    }

}
