package com.example.loggingmonitoring;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/logging")
public class LoggingController {
    private final LoggingService service;

    public LoggingController(LoggingService service) {
        this.service = service;
    }

    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok(service.createGreeting());
    }

    @PostMapping("/validate")
    public ResponseEntity<String> validate(@Valid @RequestBody DemoRequest request) {
        return ResponseEntity.ok(service.validateMessage(request.message()));
    }

    @GetMapping("/failure")
    public ResponseEntity<String> failure() {
        service.simulateFailure();
        return ResponseEntity.ok("This response will not be reached");
    }
}
