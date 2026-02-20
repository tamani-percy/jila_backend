package com.spring.jila.controllers;

import com.spring.jila.dtos.requests.VehicleRequest;
import com.spring.jila.dtos.responses.VehicleResponse;
import com.spring.jila.services.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehicles/")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("{id}")
    public ResponseEntity<VehicleResponse> getVehicleByID(@PathVariable("id") Long id) {
        return ResponseEntity.ok(vehicleService.getVehicleById(id));
    }

    @GetMapping("all")
    public ResponseEntity<List<VehicleResponse>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    @DeleteMapping("")
    public void deleteVehicleByID(@RequestParam("id") Long id) {
        vehicleService.deleteVehicle(id);
    }

    @PatchMapping("")
    public ResponseEntity<VehicleResponse> updateVehicleByID(@RequestBody VehicleRequest request) {
        return ResponseEntity.ok(vehicleService.updateVehicle(request));
    }

    @PostMapping("")
    public ResponseEntity<VehicleResponse> createVehicle(@RequestBody VehicleRequest request) {
        return ResponseEntity.ok(vehicleService.createVehicle(request));
    }
}
