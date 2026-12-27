package com.rohan.zomato.dto.response;

import com.rohan.zomato.enums.OfferStatus;
import lombok.Data;

@Data
public class OfferResponse {

    private Long id;
    private String offerCode;
    private Double discountPercentage;
    private Double minimumOrderAmount;
    private OfferStatus status;
}
