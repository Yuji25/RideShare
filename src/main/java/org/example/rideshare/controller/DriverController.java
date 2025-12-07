package org.example.rideshare.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.example.rideshare.dto.RideResponse;
import org.example.rideshare.exception.BadRequestException;
import org.example.rideshare.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * DriverController - Handles driver-specific endpoints
 * All endpoints require JWT authentication with ROLE_DRIVER
 */
@RestController
@RequestMapping("/api/v1/driver")
public class DriverController {

    @Autowired
    private RideService rideService;

    /**
     * GET /api/v1/driver/rides/requests
     * Get all pending ride requests (DRIVER only)
     * Requires: JWT token with ROLE_DRIVER
     */
    @GetMapping("/rides/requests")
    public ResponseEntity<List<RideResponse>> getPendingRequests(HttpServletRequest httpRequest) {


        String username = (String) httpRequest.getAttribute("username");


        if (username == null) {
            throw new BadRequestException("Authentication required. Please provide valid JWT token.");
        }

        List<RideResponse> requests = rideService.getPendingRequests(username);

        return ResponseEntity.ok(requests);
    }

    /**
     * POST /api/v1/driver/rides/{rideId}/accept
     * Accept a ride request (DRIVER only)
     * Requires: JWT token with ROLE_DRIVER
     */
    @PostMapping("/rides/{rideId}/accept")
    public ResponseEntity<RideResponse> acceptRide(
            @PathVariable String rideId,
            HttpServletRequest httpRequest) {


        String username = (String) httpRequest.getAttribute("username");


        if (username == null) {
            throw new BadRequestException("Authentication required. Please provide valid JWT token.");
        }


        RideResponse response = rideService.acceptRide(username, rideId);

        return ResponseEntity.ok(response);
    }
}

