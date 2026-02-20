package com.spring.jila.controllers;

import com.spring.jila.dtos.requests.RideRequestRequest;
import com.spring.jila.dtos.responses.RideRequestResponse;
import com.spring.jila.services.RideRequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ride-requests/")
public class RideRequestController {

    private final RideRequestService rideRequestService;

    public RideRequestController(RideRequestService rideRequestService) {
        this.rideRequestService = rideRequestService;
    }

    @GetMapping("{id}")
    public ResponseEntity<RideRequestResponse> getRideRequest(@PathVariable Long id) {
        return ResponseEntity.ok(rideRequestService.getRideRequestById(id));
    }

    @GetMapping("rider/{riderId}/status/{status}")
    public ResponseEntity<List<RideRequestResponse>> getRideRequestsByStatusAndRider(@PathVariable("status") String status, @PathVariable Long riderId) {
        return ResponseEntity.ok(rideRequestService.getRideRequestsByStatusAndRider(status, riderId));
    }

    @GetMapping("rider/{riderId}")
    public ResponseEntity<List<RideRequestResponse>> getRideRequestsByRider( @PathVariable Long riderId) {
        return ResponseEntity.ok(rideRequestService.getRideRequestsByRider(riderId));
    }

    @GetMapping("all")
    public ResponseEntity<List<RideRequestResponse>> getAllRideRequests() {
        return ResponseEntity.ok(rideRequestService.getAllRideRequests());
    }

    @DeleteMapping("{id}")
    public void deleteRideRequest(@PathVariable Long id) {
        rideRequestService.deleteRideRequest(id);
    }

    @PatchMapping("")
    public ResponseEntity<RideRequestResponse> updateRideRequest(@RequestBody RideRequestRequest rideRequestRequest) {
        return ResponseEntity.ok(rideRequestService.updateRideRequest(rideRequestRequest));
    }

    @PostMapping("")
    public ResponseEntity<RideRequestResponse> createRideRequest(@RequestBody RideRequestRequest rideRequestRequest) {
        return ResponseEntity.ok(rideRequestService.createRideRequest(rideRequestRequest));
    }

    @PostMapping("cancel/rider/{id}")
    public ResponseEntity<Boolean> cancelRideRequests(@PathVariable("id") Long id) {
        return ResponseEntity.ok(rideRequestService.cancelRideRequests(id));
    }

    @PostMapping("cancel/{id}")
    public ResponseEntity<Boolean> cancelRideRequest(@PathVariable("id") Long id) {
        return ResponseEntity.ok(rideRequestService.cancelRideRequest(id));
    }
}
