package com.spring.jila.controllers;

import com.spring.jila.dtos.requests.DriverRequest;
import com.spring.jila.dtos.responses.DriverResponse;
import com.spring.jila.services.DriverService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/drivers/")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @GetMapping("{id}")
    public ResponseEntity<DriverResponse> getDriver(@PathVariable Long id) {
        return ResponseEntity.ok(driverService.getDriverById(id));
    }

    @GetMapping("all")
    public ResponseEntity<List<DriverResponse>> getAllDrivers() {
        return ResponseEntity.ok(driverService.getAllDrivers());
    }

    @PostMapping("")
    public ResponseEntity<DriverResponse> addDriver(@RequestBody DriverRequest driverRequest) {
        return ResponseEntity.ok(driverService.createDriver(driverRequest));
    }

    @DeleteMapping("{id}")
    public void deleteDriver(@PathVariable Long id) {
        driverService.deleteDriver(id);
    }

    @PatchMapping("")
    public ResponseEntity<DriverResponse> updateDriver(@RequestBody DriverRequest driverRequest) {
        return ResponseEntity.ok(driverService.updateDriver(driverRequest));
    }
}
