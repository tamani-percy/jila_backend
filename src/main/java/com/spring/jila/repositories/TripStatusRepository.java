package com.spring.jila.repositories;

import com.spring.jila.models.ride.ETripStatus;
import com.spring.jila.models.ride.TripStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TripStatusRepository extends JpaRepository<TripStatus,Long> {
    Optional<TripStatus> findByTripStatus(ETripStatus eTripStatus);


}
