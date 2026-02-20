package com.spring.jila.repositories;

import com.spring.jila.models.payment.EPaymentMethod;
import com.spring.jila.models.payment.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentMethodRepository extends JpaRepository<PaymentMethod, Long> {
    Optional<PaymentMethod> findByPaymentMethod(EPaymentMethod ePaymentMethod);
}
