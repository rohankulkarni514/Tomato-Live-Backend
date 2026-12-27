package com.rohan.zomato.controller;

import com.rohan.zomato.dto.request.PaymentWebhookRequest;
import com.rohan.zomato.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/webhook")
    public String webhook(@RequestBody PaymentWebhookRequest request) {

        if (paymentService.processWebhook(request)) {
            return "Payment processed successfully";
        }
        return "Payment already processed";
    }
}
