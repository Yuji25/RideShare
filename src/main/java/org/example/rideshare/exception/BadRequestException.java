package org.example.rideshare.exception;

/**
 * Custom exception for invalid request scenarios
 * Thrown when business logic validation fails
 */
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}

