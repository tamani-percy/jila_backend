package com.spring.jila.models.user;

import com.spring.jila.models.ride.RideRequest;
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
@Table(name = "riders")
public class Rider extends User {

    @OneToMany(mappedBy = "rider", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RideRequest> rideRequests = new ArrayList<>();
}
