package com.Kata.PotterKata;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@Component
public class PriceCalculatorService {

    public double calculatePrice(List<Integer> basket) {
        // Fast guard clause for empty or uninitialized baskets
        if (basket == null || basket.isEmpty()) {
            return 0.0;
        }

        // 1. Count occurrences of each book dynamically using a Map
        Map<Integer, Integer> counts = new HashMap<>();
        for (int bookId : basket) {
            counts.put(bookId, counts.getOrDefault(bookId, 0) + 1);
        }

        List<Integer> sets = new ArrayList<>();

        // 2. Form unique sets greedily
        while (true) {
            int uniqueBooksInSet = 0;

            // Loop through all unique items currently in our map
            for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
                if (entry.getValue() > 0) {
                    uniqueBooksInSet++;
                    counts.put(entry.getKey(), entry.getValue() - 1); // Deduct 1 copy
                }
            }

            // If no unique books are left to form even a set of 1, we are done
            if (uniqueBooksInSet == 0) {
                break;
            }
            
            sets.add(uniqueBooksInSet);
        }

        // 3. Optimize specific (5, 3) edge case combinations into optimal (4, 4) pairs
        while (sets.contains(5) && sets.contains(3)) {
            sets.remove(Integer.valueOf(5));
            sets.remove(Integer.valueOf(3));
            sets.add(4);
            sets.add(4);
        }

        // 4. Calculate the final cumulative price based on the optimized set sizes
        double total = 0;
        for (int size : sets) {
            if (size == 1) total += 50.0;
            if (size == 2) total += 2 * 50 * 0.95;  // 5% discount
            if (size == 3) total += 3 * 50 * 0.90;  // 10% discount
            if (size == 4) total += 4 * 50 * 0.80;  // 20% discount
            if (size == 5) total += 5 * 50 * 0.75;  // 25% discount
        }
        
        return total;
    }

}
