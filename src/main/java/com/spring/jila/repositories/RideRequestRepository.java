package com.spring.jila.repositories;

import com.spring.jila.models.ride.RideRequest;
import com.spring.jila.models.ride.RideRequestStatus;
import com.spring.jila.models.ride.Trip;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RideRequestRepository extends JpaRepository<RideRequest, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM RideRequest r WHERE r.id = :id")
    Optional<RideRequest> findByIdForUpdate(@Param("id") Long id);

    Optional<List<RideRequest>> findAllByRiderId(Long riderId);

    Boolean existsByRiderIdAndRideRequestStatus(Long riderId, RideRequestStatus status);

    Optional<RideRequest> findByTrip(Trip trip);

   List<RideRequest> findByRideRequestStatusAndRiderId(RideRequestStatus status, Long riderId);

}
