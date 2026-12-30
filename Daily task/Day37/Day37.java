package com.hcl.daily.day37;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@SpringBootApplication
public class Day37 {

    private static final Logger logger = LoggerFactory.getLogger(Day37.class);

    public static void main(String[] args) {
        SpringApplication.run(Day37.class, args);
    }

    @org.springframework.context.annotation.Bean
    CommandLineRunner demonstrateLogging() {
        return args -> {
            logger.info("Application startup completed");
            String requestId = UUID.randomUUID().toString();
            try {
                MDC.put("correlationId", requestId);
                logger.info("Demo request received: requestId={}", requestId);
                logger.debug("Detailed diagnostic information for request");
                logger.warn("Demonstration warning: retry may be required");
            } finally {
                MDC.clear();
            }
        };
    }

    @RestController
    static class MonitoringController {
        private static final Logger logger =
                LoggerFactory.getLogger(MonitoringController.class);

        @GetMapping("/api/status")
        String status() {
            logger.info("Status endpoint called");
            return "Application is running";
        }
    }
}
