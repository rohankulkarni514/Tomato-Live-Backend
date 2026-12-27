package com.rohan.zomato.dto.request;

import com.rohan.zomato.enums.OrderStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class FoodOrderRequest {

    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotNull(message = "Restaurant ID is required")
    private Long restaurantId;

    @NotNull(message = "Rider ID is required")
    private Long riderId;

    @NotNull(message = "Offer ID is required")
    private Long offerId;

    @NotNull(message = "Total amount is required")
    @Positive(message = "Total amount must be greater than 0")
    private Double totalAmount;

    @NotNull(message = "Status is required")
    private OrderStatus status;
}
