package com.spring.jila.utilities.helpers;

import com.spring.jila.dtos.requests.VehicleRequest;
import com.spring.jila.dtos.responses.VehicleResponse;
import com.spring.jila.models.user.Vehicle;
import com.spring.jila.repositories.DriverRepository;
import org.springframework.stereotype.Component;

@Component
public class VehicleHelper {

    private final DriverRepository driverRepository;
    private final DriverHelper driverHelper;

    public VehicleHelper(DriverRepository driverRepository, DriverHelper driverHelper) {
        this.driverRepository = driverRepository;
        this.driverHelper = driverHelper;
    }

    public Vehicle toEntity(VehicleRequest vehicleRequest) {
        Vehicle vehicle = new Vehicle();
        vehicle.setMake(vehicleRequest.getMake());
        vehicle.setColor(vehicleRequest.getColor());
        vehicle.setPlateNumber(vehicleRequest.getPlateNumber());
        vehicle.setDriver(driverRepository.findById(vehicleRequest.getDriverId()).orElseThrow(null));
        vehicle.setModel(vehicleRequest.getModel());
        vehicle.setYear(vehicleRequest.getYear());
        vehicle.setChassisNumber(vehicleRequest.getChassisNumber());
        vehicle.setEngineNumber(vehicleRequest.getEngineNumber());
        return vehicle;
    }

    public VehicleResponse toResponse(Vehicle vehicle) {
        VehicleResponse vehicleResponse = new VehicleResponse();
        vehicleResponse.setPlateNumber(vehicle.getPlateNumber());
        vehicleResponse.setId(vehicle.getId());
        vehicleResponse.setMake(vehicle.getMake());
        vehicleResponse.setColor(vehicle.getColor());
        vehicleResponse.setDriver(driverHelper.toResponse(vehicle.getDriver()));
        vehicleResponse.setModel(vehicle.getModel());
        vehicleResponse.setYear(vehicle.getYear());
        vehicleResponse.setChassisNumber(vehicle.getChassisNumber());
        vehicleResponse.setEngineNumber(vehicle.getEngineNumber());
        return vehicleResponse;
    }

    public Vehicle toUpdate(VehicleRequest vehicleRequest, Vehicle existingVehicle) {
        existingVehicle.setMake(vehicleRequest.getMake());
        existingVehicle.setColor(vehicleRequest.getColor());
        existingVehicle.setDriver(driverRepository.findById(vehicleRequest.getDriverId()).orElseThrow(null));
        existingVehicle.setModel(vehicleRequest.getModel());
        existingVehicle.setYear(vehicleRequest.getYear());
        existingVehicle.setChassisNumber(vehicleRequest.getChassisNumber());
        existingVehicle.setEngineNumber(vehicleRequest.getEngineNumber());
        return existingVehicle;
    }
}
