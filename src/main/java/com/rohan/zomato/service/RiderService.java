package com.rohan.zomato.service;

import com.rohan.zomato.dto.request.LocationUpdateRequest;
import com.rohan.zomato.dto.request.RiderRequest;
import com.rohan.zomato.dto.response.RiderResponse;

import java.util.List;

public interface RiderService {

    RiderResponse createRider(RiderRequest request);

    RiderResponse getRiderById(Long id);

    List<RiderResponse> getAllRiders();

    RiderResponse updateRider(Long id, RiderRequest request);

    void deleteRider(Long id);
    void updateLocation(Long riderId, LocationUpdateRequest request);
}
