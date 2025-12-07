package org.example.rideshare.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.example.rideshare.dto.CreateRideRequest;
import org.example.rideshare.dto.RideResponse;
import org.example.rideshare.exception.BadRequestException;
import org.example.rideshare.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * RideController - Handles ride-related endpoints
 * All endpoints require JWT authentication (except auth endpoints)
 */
@RestController
@RequestMapping("/api/v1/rides")
public class RideController {

    @Autowired
    private RideService rideService;

    /**
     * POST /api/v1/rides
     * Create a new ride request (USER only)
     * Requires: JWT token with ROLE_USER
     */
    @PostMapping
    public ResponseEntity<RideResponse> createRide(
            @Valid @RequestBody CreateRideRequest request,
            HttpServletRequest httpRequest) {


        String username = (String) httpRequest.getAttribute("username");


        if (username == null) {
            throw new BadRequestException("Authentication required. Please provide valid JWT token.");
        }


        RideResponse response = rideService.createRide(username, request);

        return ResponseEntity.status(201).body(response);
    }

    /**
     * POST /api/v1/rides/{rideId}/complete
     * Complete a ride (USER or DRIVER)
     * Requires: JWT token - must be passenger or driver of the ride
     */
    @PostMapping("/{rideId}/complete")
    public ResponseEntity<RideResponse> completeRide(
            @PathVariable String rideId,
            HttpServletRequest httpRequest) {


        String username = (String) httpRequest.getAttribute("username");


        if (username == null) {
            throw new BadRequestException("Authentication required. Please provide valid JWT token.");
        }


        RideResponse response = rideService.completeRide(username, rideId);

        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/v1/rides/user/rides
     * Get all rides for the logged-in user
     * Requires: JWT token
     */
    @GetMapping("/user/rides")
    public ResponseEntity<List<RideResponse>> getUserRides(HttpServletRequest httpRequest) {


        String username = (String) httpRequest.getAttribute("username");


        if (username == null) {
            throw new BadRequestException("Authentication required. Please provide valid JWT token.");
        }


        List<RideResponse> rides = rideService.getUserRides(username);

        return ResponseEntity.ok(rides);
    }
}



