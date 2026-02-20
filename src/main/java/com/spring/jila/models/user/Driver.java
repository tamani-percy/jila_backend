package com.spring.jila.models.user;

import com.spring.jila.dtos.requests.DriverRequest;
import com.spring.jila.models.ride.Trip;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "drivers")
public class Driver extends User {

    @Column(unique = true)
    private String licenseNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_status", nullable = false)
    private DriverStatus driverStatus;

    @OneToMany(mappedBy = "driver", cascade = CascadeType.PERSIST)
    private List<Vehicle> vehicles = new ArrayList<>();

    @OneToMany(mappedBy = "driver", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Trip> trips = new ArrayList<>();

}
