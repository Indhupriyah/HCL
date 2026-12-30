package com.example.solidpatterns;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService implements NotificationSender {
    private static final Logger logger = LoggerFactory.getLogger(EmailNotificationService.class);

    @Override
    public void sendOrderConfirmation(Order order) {
        // Demonstration only: no real email is sent.
        logger.info("Email confirmation prepared for order {}", order.id());
    }
}
