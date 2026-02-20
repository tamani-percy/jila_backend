package com.spring.jila.controllers;

import com.spring.jila.dtos.requests.RiderRequest;
import com.spring.jila.dtos.responses.RiderResponse;
import com.spring.jila.services.RiderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/riders/")
public class RiderController {

    private final RiderService riderService;

    public RiderController(RiderService riderService) {
        this.riderService = riderService;
    }

    @GetMapping("{id}")
    public ResponseEntity<RiderResponse> getRiderById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(riderService.getRiderById(id));
    }

    @GetMapping("all")
    public ResponseEntity<List<RiderResponse>> getRiders() {
        return ResponseEntity.ok(riderService.getAllRiders());
    }

    @PostMapping("")
    public ResponseEntity<RiderResponse> createRider(@RequestBody RiderRequest riderRequest) {
        return ResponseEntity.ok(riderService.createRider(riderRequest));
    }

    @PatchMapping("")
    public ResponseEntity<RiderResponse> updateRider(@RequestBody RiderRequest riderRequest) {
        return ResponseEntity.ok(riderService.updateRider(riderRequest));
    }

    @DeleteMapping("{id}")
    public void deleteRider(@PathVariable("id") Long id) {
        riderService.deleteRider(id);
    }
}
