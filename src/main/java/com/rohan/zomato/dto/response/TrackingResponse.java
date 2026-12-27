package com.rohan.zomato.dto.response;

import com.rohan.zomato.enums.OrderStatus;
import lombok.Data;

@Data
public class TrackingResponse {

    private Long orderId;

    private OrderStatus status;

    private String riderName;

    private Double latitude;

    private Double longitude;

    private String eta;
}
