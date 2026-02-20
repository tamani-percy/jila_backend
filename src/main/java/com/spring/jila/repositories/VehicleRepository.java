package com.spring.jila.repositories;

import com.spring.jila.models.ride.Trip;
import com.spring.jila.models.user.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    @Query(value = "SELECT v FROM Vehicle v WHERE :trip MEMBER OF v.trips")
    Optional<Vehicle> findVehicleByTrip(@Param("trip") Trip trip);
}
