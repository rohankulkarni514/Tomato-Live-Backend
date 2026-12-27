package com.rohan.zomato.service;

import com.rohan.zomato.dto.request.FoodOrderRequest;
import com.rohan.zomato.dto.response.FoodOrderResponse;
import com.rohan.zomato.dto.response.TrackingResponse;

import java.util.List;

public interface FoodOrderService {

    FoodOrderResponse createOrder(String idempotencyKey,
                                  FoodOrderRequest request);

    FoodOrderResponse getOrderById(Long id);

    List<FoodOrderResponse> getAllOrders();

    FoodOrderResponse updateOrder(Long id, FoodOrderRequest request);

    void deleteOrder(Long id);

    TrackingResponse getOrderTracking(Long orderId);
    FoodOrderResponse dispatchOrder(Long orderId);
}
