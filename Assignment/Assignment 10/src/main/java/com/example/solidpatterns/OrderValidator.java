package com.example.solidpatterns;

import org.springframework.stereotype.Component;

@Component
public class OrderValidator {
    public void validate(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        if (order.id() == null || order.id().isBlank()) {
            throw new IllegalArgumentException("Order ID is required");
        }
        if (order.item() == null || order.item().isBlank()) {
            throw new IllegalArgumentException("Item name is required");
        }
        if (order.quantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }
}
