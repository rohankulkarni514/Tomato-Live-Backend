package com.rohan.zomato.service;

import com.rohan.zomato.dto.request.OfferRequest;
import com.rohan.zomato.dto.response.OfferResponse;

import java.util.List;

public interface OfferService {

    OfferResponse createOffer(OfferRequest request);

    OfferResponse getOfferById(Long id);

    List<OfferResponse> getAllOffers();

    OfferResponse updateOffer(Long id, OfferRequest request);

    void deleteOffer(Long id);
}
