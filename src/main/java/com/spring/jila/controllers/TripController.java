package com.spring.jila.controllers;

import com.spring.jila.dtos.requests.TripRequest;
import com.spring.jila.dtos.responses.TripResponse;
import com.spring.jila.services.TripService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trips/")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @GetMapping("{id}")
    public ResponseEntity<TripResponse> getTripById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(tripService.getTripById(id));
    }

    @GetMapping("all")
    public ResponseEntity<List<TripResponse>> getAllTrips() {
        return ResponseEntity.ok(tripService.getAllTrips());
    }

    @DeleteMapping("{id}")
    public void deleteTripById(@PathVariable("id") Long id) {
        tripService.deleteTripById(id);
    }

    @PatchMapping("")
    public ResponseEntity<TripResponse> updateTrip(@RequestBody TripRequest tripRequest) {
        return ResponseEntity.ok(tripService.updateTripById(tripRequest));
    }

    @PostMapping("")
    public ResponseEntity<TripResponse> createTrip(@RequestBody TripRequest tripRequest) {
        return ResponseEntity.ok(tripService.createTrip(tripRequest));
    }

    @PostMapping("{id}")
    public ResponseEntity<Boolean> markTripAsCompleted(@PathVariable("id") Long id) {
        return ResponseEntity.ok(tripService.markTripAsCompleted(id));
    }
}
