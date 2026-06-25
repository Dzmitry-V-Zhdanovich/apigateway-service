package com.innowise.gatewayservice.controller;

import com.innowise.gatewayservice.exception.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@Slf4j
@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/auth")
    public ResponseEntity<ErrorResponse> authFallback() {
        log.warn("Auth service fallback triggered");
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(ErrorResponse.builder()
                        .timestamp(Instant.now())
                        .status(HttpStatus.SERVICE_UNAVAILABLE.value())
                        .error("Service Unavailable")
                        .message("Authentication service is temporarily unavailable. Please try again later.")
                        .path("/api/auth")
                        .build());
    }

    @GetMapping("/users")
    public ResponseEntity<ErrorResponse> usersFallback() {
        log.warn("User service fallback triggered");
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(ErrorResponse.builder()
                        .timestamp(Instant.now())
                        .status(HttpStatus.SERVICE_UNAVAILABLE.value())
                        .error("Service Unavailable")
                        .message("User service is temporarily unavailable. Please try again later.")
                        .path("/api/v1/users")
                        .build());
    }

    @GetMapping("/orders")
    public ResponseEntity<ErrorResponse> ordersFallback() {
        log.warn("Order service fallback triggered");
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(ErrorResponse.builder()
                        .timestamp(Instant.now())
                        .status(HttpStatus.SERVICE_UNAVAILABLE.value())
                        .error("Service Unavailable")
                        .message("Order service is temporarily unavailable. Please try again later.")
                        .path("/api/orders")
                        .build());
    }
}
