package com.rohan.zomato.controller;

import com.rohan.zomato.dto.request.OfferRequest;
import com.rohan.zomato.dto.response.OfferResponse;
import com.rohan.zomato.service.OfferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/offers")
@RequiredArgsConstructor
public class OfferController {

    private final OfferService offerService;

    @PostMapping
    public OfferResponse createOffer(@Valid @RequestBody OfferRequest request) {
        return offerService.createOffer(request);
    }

    @GetMapping("/{id}")
    public OfferResponse getOfferById(@PathVariable Long id) {
        return offerService.getOfferById(id);
    }

    @GetMapping
    public List<OfferResponse> getAllOffers() {
        return offerService.getAllOffers();
    }

    @PutMapping("/{id}")
    public OfferResponse updateOffer(@PathVariable Long id,
                                     @Valid @RequestBody OfferRequest request) {
        return offerService.updateOffer(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteOffer(@PathVariable Long id) {
        offerService.deleteOffer(id);
    }
}
