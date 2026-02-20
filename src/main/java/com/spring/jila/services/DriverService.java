package com.spring.jila.services;

import com.spring.jila.dtos.requests.DriverRequest;
import com.spring.jila.dtos.responses.DriverResponse;
import com.spring.jila.models.user.Driver;
import com.spring.jila.repositories.DriverRepository;
import com.spring.jila.utilities.helpers.DriverHelper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DriverService {

    private final DriverRepository driverRepository;
    private final DriverHelper driverHelper;

    public DriverService(DriverRepository driverRepository, DriverHelper driverHelper) {
        this.driverRepository = driverRepository;
        this.driverHelper = driverHelper;
    }

    public DriverResponse createDriver(DriverRequest driverRequest) {
        Driver driver = driverRepository.save(driverHelper.toEntity(driverRequest));
        return driverHelper.toResponse(driver);
    }

    public List<DriverResponse> getAllDrivers() {
        return driverRepository.findAll().stream().map(driverHelper::toResponse
        ).toList();
    }

    public DriverResponse getDriverById(Long id) {
        return driverHelper.toResponse(driverRepository.findById(id).orElseThrow(null));
    }

    public void deleteDriver(Long id) {
        driverRepository.deleteById(id);
    }

    public DriverResponse updateDriver(DriverRequest driverRequest) {
        Optional<Driver> optionalDriver = driverRepository.findById(driverRequest.getId());
        if (optionalDriver.isPresent()) {
            Driver existingDriver = optionalDriver.get();
            Driver updatedDriver = driverHelper.toUpdate(driverRequest, existingDriver);
            Driver savedDriver = driverRepository.save(updatedDriver);
            return driverHelper.toResponse(savedDriver);
        }
        return null;
    }

}
