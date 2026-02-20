package com.spring.jila.services;

import com.spring.jila.dtos.requests.VehicleRequest;
import com.spring.jila.dtos.responses.VehicleResponse;
import com.spring.jila.models.user.Vehicle;
import com.spring.jila.repositories.VehicleRepository;
import com.spring.jila.utilities.helpers.VehicleHelper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleHelper vehicleHelper;

    public VehicleService(VehicleRepository vehicleRepository, VehicleHelper vehicleHelper) {
        this.vehicleRepository = vehicleRepository;
        this.vehicleHelper = vehicleHelper;
    }

    public VehicleResponse createVehicle(VehicleRequest vehicleRequest) {
        Vehicle vehicle = vehicleRepository.save(vehicleHelper.toEntity(vehicleRequest));
        return vehicleHelper.toResponse(vehicle);
    }

    public List<VehicleResponse> getAllVehicles() {
        return vehicleRepository.findAll().stream().map(vehicleHelper::toResponse).toList();
    }

    public VehicleResponse getVehicleById(Long id) {
        return vehicleHelper.toResponse(vehicleRepository.findById(id).orElseThrow(null));
    }

    public void deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
    }

    public VehicleResponse updateVehicle(VehicleRequest vehicleRequest) {
        Optional<Vehicle> optionalVehicle = vehicleRepository.findById(vehicleRequest.getId());
        if (optionalVehicle.isPresent()) {
            Vehicle existingVehicle = optionalVehicle.get();
            Vehicle updatedVehicle = vehicleHelper.toUpdate(vehicleRequest, existingVehicle);
            Vehicle savedVehicle = vehicleRepository.save(updatedVehicle);
            return vehicleHelper.toResponse(savedVehicle);
        }
        return null;
    }
}
