package com.spring.jila.repositories;

import com.spring.jila.models.ride.Trip;
import com.spring.jila.models.ride.TripStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {

    boolean existsByDriverIdAndTripStatusIn(Long id, List<TripStatus> tripStatus);

    Optional<List<Trip>> findByDriverId(Long id);

    Optional<Trip> findByRideRequestRiderId(Long id);
}
