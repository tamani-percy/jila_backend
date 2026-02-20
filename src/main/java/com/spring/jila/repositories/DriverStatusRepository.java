package com.spring.jila.repositories;

import com.spring.jila.models.user.DriverStatus;
import com.spring.jila.models.user.EDriverStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DriverStatusRepository extends JpaRepository<DriverStatus, Long> {
    Optional<DriverStatus> findByDriverStatus(EDriverStatus eDriverStatus);
}
