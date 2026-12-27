package com.rohan.zomato.service.impl;

import com.rohan.zomato.dto.request.LocationUpdateRequest;
import com.rohan.zomato.dto.request.RiderRequest;
import com.rohan.zomato.dto.response.RiderResponse;
import com.rohan.zomato.entity.Rider;
import com.rohan.zomato.repository.RiderRepository;
import com.rohan.zomato.service.RiderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RiderServiceImpl implements RiderService {

    private final RiderRepository riderRepository;

    @Override
    public RiderResponse createRider(RiderRequest request) {

        Rider rider = Rider.builder()
                .name(request.getName())
                .phone(request.getPhone())
                .vehicleNumber(request.getVehicleNumber())
                .build();

        rider = riderRepository.save(rider);

        return mapToResponse(rider);

    }

    @Override
    public RiderResponse getRiderById(Long id) {

        Rider rider = riderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rider not found"));

        return mapToResponse(rider);
    }

    @Override
    public List<RiderResponse> getAllRiders() {

        return riderRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public RiderResponse updateRider(Long id, RiderRequest request) {

        Rider rider = riderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rider not found"));

        rider.setName(request.getName());
        rider.setPhone(request.getPhone());
        rider.setVehicleNumber(request.getVehicleNumber());

        rider = riderRepository.save(rider);

        return mapToResponse(rider);
    }

    @Override
    public void deleteRider(Long id) {
        riderRepository.deleteById(id);
    }

    private RiderResponse mapToResponse(Rider rider) {

        RiderResponse response = new RiderResponse();

        response.setId(rider.getId());
        response.setName(rider.getName());
        response.setPhone(rider.getPhone());
        response.setVehicleNumber(rider.getVehicleNumber());

        return response;
    }
    @Override
    public void updateLocation(Long riderId, LocationUpdateRequest request) {

        Rider rider = riderRepository.findById(riderId)
                .orElseThrow(() -> new RuntimeException("Rider not found"));

        rider.setLatitude(request.getLatitude());
        rider.setLongitude(request.getLongitude());
        rider.setAvailable(true);
        rider.setLastSeen(LocalDateTime.now());

        riderRepository.save(rider);
    }
}
