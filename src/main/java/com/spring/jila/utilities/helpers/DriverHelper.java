package com.spring.jila.utilities.helpers;

import com.spring.jila.dtos.requests.DriverRequest;
import com.spring.jila.dtos.responses.DriverResponse;
import com.spring.jila.models.user.Driver;
import com.spring.jila.models.user.DriverStatus;
import com.spring.jila.models.user.EDriverStatus;
import com.spring.jila.repositories.DriverStatusRepository;
import org.springframework.stereotype.Component;

@Component
public class DriverHelper {

    private final DriverStatusRepository driverStatusRepository;

    public DriverHelper(DriverStatusRepository driverStatusRepository) {
        this.driverStatusRepository = driverStatusRepository;
    }

    public Driver toEntity(DriverRequest driverRequest) {
        DriverStatus driverStatus = driverStatusRepository.findByDriverStatus(EDriverStatus.valueOf(driverRequest.getDriverStatus())).orElseThrow();
        Driver driver = new Driver();
        driver.setName(driverRequest.getName());
        driver.setNrc(driverRequest.getNrc());
        driver.setEmail(driverRequest.getEmail());
        driver.setPhoneNumber(driverRequest.getPhoneNumber());
        driver.setPasswordHash(driverRequest.getPassword());
        driver.setLicenseNumber(driverRequest.getLicenseNumber());
        driver.setDriverStatus(driverStatus);
        return driver;
    }

    public DriverResponse toResponse(Driver driver) {
        DriverResponse driverResponse = new DriverResponse();
        driverResponse.setId(driver.getId());
        driverResponse.setName(driver.getName());
        driverResponse.setNrc(driver.getNrc());
        driverResponse.setEmail(driver.getEmail());
        driverResponse.setPhoneNumber(driver.getPhoneNumber());
        driverResponse.setLicenseNumber(driver.getLicenseNumber());
        driverResponse.setDriverStatus(driver.getDriverStatus().getDriverStatus().name());
        return driverResponse;
    }

    public Driver toUpdate(DriverRequest driverRequest, Driver existingDriver) {
        existingDriver.setName(driverRequest.getName());
        existingDriver.setNrc(driverRequest.getNrc());
        existingDriver.setEmail(driverRequest.getEmail());
        existingDriver.setPhoneNumber(driverRequest.getPhoneNumber());
        existingDriver.setLicenseNumber(driverRequest.getLicenseNumber());
        return existingDriver;
    }
}
