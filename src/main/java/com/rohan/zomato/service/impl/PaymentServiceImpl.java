package com.rohan.zomato.service.impl;

import com.rohan.zomato.dto.request.PaymentWebhookRequest;
import com.rohan.zomato.entity.FoodOrder;
import com.rohan.zomato.entity.Payment;
import com.rohan.zomato.enums.OrderStatus;
import com.rohan.zomato.enums.PaymentStatus;
import com.rohan.zomato.repository.FoodOrderRepository;
import com.rohan.zomato.repository.PaymentRepository;
import com.rohan.zomato.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final FoodOrderRepository foodOrderRepository;

    @Override
    public boolean processWebhook(PaymentWebhookRequest request) {

        //System.out.println("Received Signature: [" + request.getSignature() + "]");

        // Idempotency
        if (paymentRepository.findByTransactionId(request.getTransactionId()).isPresent()) {
            return false;
        }

        // Mock signature verification
        if (!"SECRET123".equals(request.getSignature())) {
            throw new RuntimeException("Invalid payment signature");
        }

        FoodOrder order = foodOrderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Payment payment = Payment.builder()
                .transactionId(request.getTransactionId())
                .signature(request.getSignature())
                .status(request.getStatus())
                .order(order)
                .build();

        paymentRepository.save(payment);

        if (request.getStatus() == PaymentStatus.SUCCESS) {
            order.setStatus(OrderStatus.ACCEPTED);
            foodOrderRepository.save(order);
        }
        return true;
    }
}
