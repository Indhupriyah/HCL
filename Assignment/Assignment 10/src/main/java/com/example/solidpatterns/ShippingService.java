package com.example.solidpatterns;

import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    private final ShippingCostStrategy strategy;

    // Constructor injection: caller can supply any compatible strategy.
    public ShippingService(ShippingCostStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(double weightKg) {
        return strategy.calculateCost(weightKg);
    }
}
