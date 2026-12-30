package com.example.solidpatterns;

import org.springframework.stereotype.Component;

public class ExpressShippingStrategy implements ShippingCostStrategy {
    @Override
    public double calculateCost(double weightKg) {
        if (weightKg <= 0) {
            throw new IllegalArgumentException("Weight must be greater than zero");
        }
        return 80.0 + (weightKg * 20.0);
    }
}
