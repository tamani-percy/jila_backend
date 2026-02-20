package com.spring.jila.repositories;

import com.spring.jila.models.payment.EPaymentStatus;
import com.spring.jila.models.payment.PaymentStatus;
import com.spring.jila.models.user.DriverStatus;
import com.spring.jila.models.user.EDriverStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentStatusRepository extends JpaRepository<PaymentStatus, Long> {
    Optional<PaymentStatus> findByPaymentStatus(EPaymentStatus ePaymentStatus);
}
