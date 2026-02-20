package com.spring.jila.repositories;

import com.spring.jila.models.ride.Trip;
import com.spring.jila.models.user.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    @Query(value = "SELECT v FROM Driver v WHERE :trip MEMBER OF v.trips")
    Optional<Driver> findDriverByTrip(@Param("trip") Trip trip);
}
