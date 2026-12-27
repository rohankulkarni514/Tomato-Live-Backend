package com.rohan.zomato.dto.response;

import com.rohan.zomato.enums.OrderStatus;
import lombok.Data;

@Data
public class FoodOrderResponse {

    private Long id;
    private String customerName;
    private String restaurantName;
    private String riderName;
    private String offerCode;
    private Double totalAmount;
    private OrderStatus status;
}
