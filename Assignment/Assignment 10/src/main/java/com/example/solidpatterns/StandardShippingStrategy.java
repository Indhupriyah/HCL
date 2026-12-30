package com.example.solidpatterns;

import org.springframework.stereotype.Component;

@Component
public class StandardShippingStrategy implements ShippingCostStrategy {
    @Override
    public double calculateCost(double weightKg) {
        validateWeight(weightKg);
        return 40.0 + (weightKg * 10.0);
    }

    private void validateWeight(double weightKg) {
        if (weightKg <= 0) {
            throw new IllegalArgumentException("Weight must be greater than zero");
        }
    }
}
