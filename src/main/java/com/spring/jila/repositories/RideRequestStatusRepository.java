package com.spring.jila.repositories;

import com.spring.jila.models.ride.ERideRequestStatus;
import com.spring.jila.models.ride.RideRequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RideRequestStatusRepository extends JpaRepository<RideRequestStatus, Long> {
    Optional<RideRequestStatus> findByRideRequestStatus(ERideRequestStatus eRideRequestStatus);
}
