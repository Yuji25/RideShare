package org.example.rideshare.service;

import org.example.rideshare.dto.CreateRideRequest;
import org.example.rideshare.dto.RideResponse;
import org.example.rideshare.exception.BadRequestException;
import org.example.rideshare.exception.NotFoundException;
import org.example.rideshare.model.Ride;
import org.example.rideshare.model.User;
import org.example.rideshare.repository.RideRepository;
import org.example.rideshare.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private UserRepository userRepository;


    public RideResponse createRide(String username, CreateRideRequest request) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));


        if (!"ROLE_USER".equals(user.getRole())) {
            throw new BadRequestException("Only users with ROLE_USER can request rides");
        }


        Ride ride = Ride.builder()
                .userId(user.getId())
                .pickupLocation(request.getPickupLocation())
                .dropLocation(request.getDropLocation())
                .status("REQUESTED")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        rideRepository.save(ride);

        return mapToResponse(ride);
    }

    /**
     * Get all pending ride requests (DRIVER only)
     * @param username logged in driver username
     * @return list of pending rides
     */
    public List<RideResponse> getPendingRequests(String username) {

        User driver = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("Driver not found"));


        if (!"ROLE_DRIVER".equals(driver.getRole())) {
            throw new BadRequestException("Only users with ROLE_DRIVER can view pending requests");
        }


        return rideRepository.findByStatus("REQUESTED")
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    public RideResponse acceptRide(String username, String rideId) {

        User driver = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("Driver not found"));


        if (!"ROLE_DRIVER".equals(driver.getRole())) {
            throw new BadRequestException("Only users with ROLE_DRIVER can accept rides");
        }


        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));


        if (!"REQUESTED".equals(ride.getStatus())) {
            throw new BadRequestException("Ride must be in REQUESTED status to accept");
        }


        ride.setDriverId(driver.getId());
        ride.setStatus("ACCEPTED");
        ride.setUpdatedAt(LocalDateTime.now());

        rideRepository.save(ride);

        return mapToResponse(ride);
    }


    public RideResponse completeRide(String username, String rideId) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));


        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));


        boolean isPassenger = ride.getUserId().equals(user.getId());
        boolean isDriver = ride.getDriverId() != null && ride.getDriverId().equals(user.getId());

        if (!isPassenger && !isDriver) {
            throw new BadRequestException("Unauthorized to complete this ride");
        }


        if (!"ACCEPTED".equals(ride.getStatus())) {
            throw new BadRequestException("Ride must be in ACCEPTED status to complete");
        }


        ride.setStatus("COMPLETED");
        ride.setUpdatedAt(LocalDateTime.now());

        rideRepository.save(ride);

        return mapToResponse(ride);
    }


    public List<RideResponse> getUserRides(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));


        return rideRepository.findByUserId(user.getId())
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    private RideResponse mapToResponse(Ride ride) {
        return RideResponse.builder()
                .id(ride.getId())
                .userId(ride.getUserId())
                .driverId(ride.getDriverId())
                .pickupLocation(ride.getPickupLocation())
                .dropLocation(ride.getDropLocation())
                .status(ride.getStatus())
                .createdAt(ride.getCreatedAt())
                .updatedAt(ride.getUpdatedAt())
                .build();
    }
}

