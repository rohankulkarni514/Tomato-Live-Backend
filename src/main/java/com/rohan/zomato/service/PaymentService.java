package com.rohan.zomato.service;

import com.rohan.zomato.dto.request.PaymentWebhookRequest;

public interface PaymentService {

    boolean processWebhook(PaymentWebhookRequest request);

}
