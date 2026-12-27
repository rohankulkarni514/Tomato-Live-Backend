package com.rohan.zomato.dto.request;

import com.rohan.zomato.enums.PaymentStatus;
import lombok.Data;

@Data
public class PaymentWebhookRequest {

    private Long orderId;

    private String transactionId;

    private String signature;

    private PaymentStatus status;
}
