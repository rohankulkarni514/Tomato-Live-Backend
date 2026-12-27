package com.rohan.zomato.controller;

import com.rohan.zomato.dto.request.FoodOrderRequest;
import com.rohan.zomato.dto.response.FoodOrderResponse;
import com.rohan.zomato.dto.response.TrackingResponse;
import com.rohan.zomato.service.FoodOrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class FoodOrderController {

    private final FoodOrderService foodOrderService;

    @PostMapping
    public FoodOrderResponse createOrder(
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @Valid @RequestBody FoodOrderRequest request) {

        return foodOrderService.createOrder(idempotencyKey, request);
    }

    @GetMapping("/{id}")
    public FoodOrderResponse getOrderById(@PathVariable Long id) {
        return foodOrderService.getOrderById(id);
    }

    @GetMapping
    public List<FoodOrderResponse> getAllOrders() {
        return foodOrderService.getAllOrders();
    }

    @PutMapping("/{id}")
    public FoodOrderResponse updateOrder(@PathVariable Long id,
                                         @Valid @RequestBody FoodOrderRequest request) {
        return foodOrderService.updateOrder(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        foodOrderService.deleteOrder(id);
    }

    @PutMapping("/{id}/dispatch")
    public FoodOrderResponse dispatchOrder(@PathVariable Long id) {

        return foodOrderService.dispatchOrder(id);
    }

    @GetMapping("/{id}/tracking")
    public TrackingResponse getTracking(@PathVariable Long id) {
        return foodOrderService.getOrderTracking(id);
    }
}