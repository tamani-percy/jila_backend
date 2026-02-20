package com.spring.jila.models.ride;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ride_request_statuses")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class RideRequestStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(length = 24, nullable = false, unique = true)
    private ERideRequestStatus rideRequestStatus;
}
