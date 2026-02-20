package com.spring.jila.utilities.helpers;

import com.spring.jila.dtos.requests.RiderRequest;
import com.spring.jila.dtos.responses.RiderResponse;
import com.spring.jila.models.user.Rider;
import org.springframework.stereotype.Component;

@Component
public class RiderHelper {

    public Rider toEntity(RiderRequest riderRequest) {
        Rider rider = new Rider();
        rider.setName(riderRequest.getName());
        rider.setNrc(riderRequest.getNrc());
        rider.setEmail(riderRequest.getEmail());
        rider.setPhoneNumber(riderRequest.getPhoneNumber());
        rider.setPasswordHash(riderRequest.getPassword());
        return rider;
    }

    public RiderResponse toResponse(Rider rider) {
        RiderResponse riderResponse = new RiderResponse();
        riderResponse.setId(rider.getId());
        riderResponse.setName(rider.getName());
        riderResponse.setNrc(rider.getNrc());
        riderResponse.setEmail(rider.getEmail());
        riderResponse.setPhoneNumber(rider.getPhoneNumber());
        return riderResponse;
    }

    public Rider toUpdate(RiderRequest riderRequest, Rider existingRider) {
        existingRider.setName(riderRequest.getName());
        existingRider.setNrc(riderRequest.getNrc());
        existingRider.setEmail(riderRequest.getEmail());
        existingRider.setPhoneNumber(riderRequest.getPhoneNumber());
        return existingRider;
    }
}
