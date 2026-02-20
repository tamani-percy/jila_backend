package com.spring.jila.models.ride;

import com.spring.jila.models.payment.Payment;
import com.spring.jila.models.user.Driver;
import com.spring.jila.models.user.Vehicle;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "trips", uniqueConstraints = {
        @UniqueConstraint(name = "uq_trip_request", columnNames = "request_id")
})
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime startedAt = LocalDateTime.now();
    private LocalDateTime endedAt;
    private Double distance;
    private Double fareTotal;

    @ManyToOne
    @JoinColumn(name = "trip_status", nullable = false)
    private TripStatus tripStatus;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "driver_id", referencedColumnName = "id")
    private Driver driver;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "vehicle_id", referencedColumnName = "id")
    private Vehicle vehicle;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "payment", referencedColumnName = "id")
    private Payment payment;

    @OneToOne(optional = false)
    @JoinColumn(name = "request_id", nullable = false, unique = true, foreignKey = @ForeignKey(name = "fk_trip_request"))
    private RideRequest rideRequest;
}
