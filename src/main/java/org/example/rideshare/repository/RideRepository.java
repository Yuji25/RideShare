package org.example.rideshare.repository;

import org.example.rideshare.model.Ride;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface RideRepository extends MongoRepository<Ride, String> {


    List<Ride> findByUserId(String userId);


    List<Ride> findByStatus(String status);


    List<Ride> findByDriverId(String driverId);


    Optional<Ride> findByIdAndUserId(String id, String userId);
}

