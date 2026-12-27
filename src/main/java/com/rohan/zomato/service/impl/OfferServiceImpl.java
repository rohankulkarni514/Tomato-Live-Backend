package com.rohan.zomato.service.impl;

import com.rohan.zomato.dto.request.OfferRequest;
import com.rohan.zomato.dto.response.OfferResponse;
import com.rohan.zomato.entity.Offer;
import com.rohan.zomato.repository.OfferRepository;
import com.rohan.zomato.service.OfferService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class OfferServiceImpl implements OfferService {

    private final OfferRepository offerRepository;

    @Override
    public OfferResponse createOffer(OfferRequest request) {

        Offer offer = Offer.builder()
                .offerCode(request.getOfferCode())
                .discountPercentage(request.getDiscountPercentage())
                .minimumOrderAmount(request.getMinimumOrderAmount())
                .status(request.getStatus())
                .build();

        offer = offerRepository.save(offer);

        return mapToResponse(offer);
    }

    @Override
    public OfferResponse getOfferById(Long id) {

        Offer offer = offerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Offer not found"));

        return mapToResponse(offer);
    }

    @Override
    public List<OfferResponse> getAllOffers() {

        return offerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OfferResponse updateOffer(Long id, OfferRequest request) {

        Offer offer = offerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Offer not found"));

        offer.setOfferCode(request.getOfferCode());
        offer.setDiscountPercentage(request.getDiscountPercentage());
        offer.setMinimumOrderAmount(request.getMinimumOrderAmount());
        offer.setStatus(request.getStatus());

        offer = offerRepository.save(offer);

        return mapToResponse(offer);
    }

    @Override
    public void deleteOffer(Long id) {
        offerRepository.deleteById(id);
    }

    private OfferResponse mapToResponse(Offer offer) {

        OfferResponse response = new OfferResponse();

        response.setId(offer.getId());
        response.setOfferCode(offer.getOfferCode());
        response.setDiscountPercentage(offer.getDiscountPercentage());
        response.setMinimumOrderAmount(offer.getMinimumOrderAmount());
        response.setStatus(offer.getStatus());

        return response;
    }
}