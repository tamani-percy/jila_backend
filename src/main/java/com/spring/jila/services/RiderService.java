package com.spring.jila.services;

import com.spring.jila.dtos.requests.RiderRequest;
import com.spring.jila.dtos.responses.RiderResponse;
import com.spring.jila.models.user.Rider;
import com.spring.jila.repositories.RiderRepository;
import com.spring.jila.utilities.helpers.RiderHelper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RiderService {

    private final RiderRepository riderRepository;
    private final RiderHelper riderHelper;

    public RiderService(RiderRepository riderRepository, RiderHelper riderHelper) {
        this.riderRepository = riderRepository;
        this.riderHelper = riderHelper;
    }

    public RiderResponse createRider(RiderRequest riderRequest) {
        Rider rider = riderRepository.save(riderHelper.toEntity(riderRequest));
        return riderHelper.toResponse(rider);
    }

    public List<RiderResponse> getAllRiders() {
        return riderRepository.findAll().stream().map(riderHelper::toResponse).toList();
    }

    public RiderResponse getRiderById(Long id) {
        return riderHelper.toResponse(riderRepository.findById(id).orElseThrow(null));
    }

    public void deleteRider(Long id) {
        riderRepository.deleteById(id);
    }

    public RiderResponse updateRider(RiderRequest riderRequest) {
        Optional<Rider> optionalRider
                = riderRepository.findById(riderRequest.getId());
        if (optionalRider.isPresent()) {
            Rider existingRider = optionalRider.get();
            Rider updatedRider = riderHelper.toUpdate(riderRequest, existingRider);
            Rider savedRider = riderRepository.save(updatedRider);
            return riderHelper.toResponse(savedRider);
        }
        return null;
    }
}
