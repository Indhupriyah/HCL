package com.example.solidpatterns;

import org.springframework.stereotype.Service;

@Service
public class OrderApplicationService {
    private final OrderValidator validator;
    private final OrderRepository repository;
    private final NotificationSender notificationSender;

    public OrderApplicationService(OrderValidator validator,
                                   OrderRepository repository,
                                   NotificationSender notificationSender) {
        this.validator = validator;
        this.repository = repository;
        this.notificationSender = notificationSender;
    }

    public void placeOrder(Order order) {
        validator.validate(order);
        repository.save(order);
        notificationSender.sendOrderConfirmation(order);
    }
}
