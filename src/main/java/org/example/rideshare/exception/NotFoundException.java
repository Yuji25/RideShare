package org.example.rideshare.exception;

/**
 * Custom exception for resource not found scenarios
 * Thrown when requested entity (User, Ride) doesn't exist in database
 */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}


