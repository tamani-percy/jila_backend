package com.spring.jila.configs.initialisers;

import com.spring.jila.models.payment.EPaymentMethod;
import com.spring.jila.models.payment.EPaymentStatus;
import com.spring.jila.models.payment.PaymentMethod;
import com.spring.jila.models.payment.PaymentStatus;
import com.spring.jila.models.ride.ERideRequestStatus;
import com.spring.jila.models.ride.ETripStatus;
import com.spring.jila.models.ride.RideRequestStatus;
import com.spring.jila.models.ride.TripStatus;
import com.spring.jila.models.user.DriverStatus;
import com.spring.jila.models.user.EDriverStatus;
import com.spring.jila.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitialiser {

    @Bean
    public CommandLineRunner initEnums(DriverStatusRepository driverStatusRepository, PaymentMethodRepository paymentMethodRepository, PaymentStatusRepository paymentStatusRepository, RideRequestStatusRepository rideRequestStatusRepository, TripStatusRepository tripStatusRepository) {
        return args -> {

            for (EDriverStatus driverStatus : EDriverStatus.values()) {
                if (driverStatusRepository.findByDriverStatus(driverStatus).isEmpty()) {
                    driverStatusRepository.save(new DriverStatus(null, driverStatus));
                }
            }

            for (EPaymentMethod paymentMethod : EPaymentMethod.values()) {
                if (paymentMethodRepository.findByPaymentMethod(paymentMethod).isEmpty()) {
                    paymentMethodRepository.save(new PaymentMethod(null, paymentMethod));
                }
            }

            for (EPaymentStatus paymentStatus : EPaymentStatus.values()) {
                if (paymentStatusRepository.findByPaymentStatus(paymentStatus).isEmpty()) {
                    paymentStatusRepository.save(new PaymentStatus(null, paymentStatus));
                }
            }

            for (ERideRequestStatus rideRequestStatus : ERideRequestStatus.values()) {
                if (rideRequestStatusRepository.findByRideRequestStatus(rideRequestStatus).isEmpty()) {
                    rideRequestStatusRepository.save(new RideRequestStatus(null, rideRequestStatus));
                }
            }

            for (ETripStatus tripStatus : ETripStatus.values()) {
                if (tripStatusRepository.findByTripStatus(tripStatus).isEmpty()) {
                    tripStatusRepository.save(new TripStatus(null, tripStatus));
                }
            }
        };
    }
}
