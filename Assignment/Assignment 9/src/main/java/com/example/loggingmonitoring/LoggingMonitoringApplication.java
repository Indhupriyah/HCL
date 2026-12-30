package com.example.loggingmonitoring;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LoggingMonitoringApplication {
    private static final Logger logger =
            LoggerFactory.getLogger(LoggingMonitoringApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(LoggingMonitoringApplication.class, args);
        logger.info("Logging and Monitoring application started successfully");
    }
}
