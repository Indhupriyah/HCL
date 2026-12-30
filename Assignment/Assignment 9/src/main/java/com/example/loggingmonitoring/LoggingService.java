package com.example.loggingmonitoring;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class LoggingService {
    private static final Logger logger = LoggerFactory.getLogger(LoggingService.class);

    public String createGreeting() {
        logger.info("Greeting request processed");
        return "Hello! Logging is configured.";
    }

    public String validateMessage(String message) {
        logger.info("Validation request processed successfully");
        return "Accepted message";
    }

    public void simulateFailure() {
        logger.error("Simulated service operation failed");
        throw new IllegalStateException("The requested service operation failed");
    }
}
