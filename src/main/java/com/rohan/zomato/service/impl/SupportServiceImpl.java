package com.rohan.zomato.service.impl;

import com.rohan.zomato.dto.request.SupportRequest;
import com.rohan.zomato.dto.response.SupportResponse;
import com.rohan.zomato.entity.FoodOrder;
import com.rohan.zomato.enums.OrderStatus;
import com.rohan.zomato.repository.FoodOrderRepository;
import com.rohan.zomato.service.SupportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SupportServiceImpl implements SupportService {

    private final FoodOrderRepository foodOrderRepository;

    @Override
    public SupportResponse askQuestion(SupportRequest request) {

        FoodOrder order = foodOrderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        String question = request.getQuestion().toLowerCase();
        String answer;

        if (question.contains("where")) {

            switch (order.getStatus()) {

                case PLACED ->
                        answer = "Your order has been placed successfully.";

                case ACCEPTED ->
                        answer = "The restaurant has accepted your order.";

                case READY ->
                        answer = "Your order is ready and waiting for pickup.";

                case PICKED_UP ->
                        answer = "Your rider has picked up the order and is on the way.";

                case DELIVERED ->
                        answer = "Your order has been delivered.";

                case CANCELLED ->
                        answer = "Your order has been cancelled.";

                default ->
                        answer = "Current order status: " + order.getStatus();
            }

        } else if (question.contains("late")) {

            if (order.getStatus() == OrderStatus.PICKED_UP) {

                answer = "Your rider is on the way. Please wait a few minutes.";

            } else if (order.getStatus() == OrderStatus.READY) {

                answer = "The order is waiting for rider pickup.";

            } else {

                answer = "Your order is currently " + order.getStatus();
            }

        } else {

            answer = "Sorry, I can currently answer questions about order status and delays only.";
        }

        return new SupportResponse(answer);
    }
}
