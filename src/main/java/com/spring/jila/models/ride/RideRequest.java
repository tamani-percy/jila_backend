package com.spring.jila.models.ride;

import com.spring.jila.models.user.Rider;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "ride_requests")
public class RideRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pickupLocation;
    private String dropOffLocation;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime requestedAt;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "rider_id", referencedColumnName = "id")
    private Rider rider;

    @ManyToOne
    @JoinColumn(name = "ride_request_status", nullable = false)
    private RideRequestStatus rideRequestStatus;

    @OneToOne(mappedBy = "rideRequest", fetch = FetchType.LAZY)
    private Trip trip;
}
