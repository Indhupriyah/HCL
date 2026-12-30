package com.example.loggingmonitoring;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/logging")
public class LoggingController {
    private final LoggingService loggingService;

    public LoggingController(LoggingService loggingService) {
        this.loggingService = loggingService;
    }

    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok(loggingService.createGreeting());
    }

    @PostMapping("/validate")
    public ResponseEntity<String> validate(@Valid @RequestBody DemoRequest request) {
        return ResponseEntity.ok(loggingService.validateMessage(request.message()));
    }

    @GetMapping("/failure")
    public ResponseEntity<String> failure() {
        loggingService.simulateFailure();
        return ResponseEntity.ok("This response will not be reached");
    }
}
