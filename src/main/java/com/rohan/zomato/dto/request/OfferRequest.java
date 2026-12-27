package com.rohan.zomato.dto.request;

import com.rohan.zomato.enums.OfferStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class OfferRequest {

    @NotBlank(message = "Offer code is required")
    private String offerCode;

    @NotNull(message = "Discount percentage is required")
    @DecimalMin(value = "0.0")
    @DecimalMax(value = "100.0")
    private Double discountPercentage;

    @NotNull(message = "Minimum order amount is required")
    @PositiveOrZero
    private Double minimumOrderAmount;

    @NotNull(message = "Status is required")
    private OfferStatus status;
}
