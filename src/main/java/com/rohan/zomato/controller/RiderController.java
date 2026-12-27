package com.rohan.zomato.controller;

import com.rohan.zomato.dto.request.LocationUpdateRequest;
import com.rohan.zomato.dto.request.RiderRequest;
import com.rohan.zomato.dto.response.RiderResponse;
import com.rohan.zomato.service.RiderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/riders")
@RequiredArgsConstructor
public class RiderController {

    private final RiderService riderService;

    @PostMapping
    public RiderResponse createRider(@Valid @RequestBody RiderRequest request) {
        return riderService.createRider(request);
    }

    @GetMapping("/{id}")
    public RiderResponse getRiderById(@PathVariable Long id) {
        return riderService.getRiderById(id);
    }

    @GetMapping
    public List<RiderResponse> getAllRiders() {
        return riderService.getAllRiders();
    }

    @PutMapping("/{id}")
    public RiderResponse updateRider(@PathVariable Long id,
                                     @Valid @RequestBody RiderRequest request) {
        return riderService.updateRider(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteRider(@PathVariable Long id) {
        riderService.deleteRider(id);
    }

    @PutMapping("/{id}/location")
    public String updateLocation(@PathVariable Long id,
                                 @RequestBody LocationUpdateRequest request) {

        riderService.updateLocation(id, request);
        return "Location updated successfully";
    }
}
