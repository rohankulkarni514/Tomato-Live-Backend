package com.rohan.zomato.service.impl;

import com.rohan.zomato.dto.request.FoodOrderRequest;
import com.rohan.zomato.dto.response.FoodOrderResponse;
import com.rohan.zomato.dto.response.TrackingResponse;
import com.rohan.zomato.entity.*;
import com.rohan.zomato.enums.OrderStatus;
import com.rohan.zomato.repository.*;
import com.rohan.zomato.service.FoodOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FoodOrderServiceImpl implements FoodOrderService {

    private final FoodOrderRepository foodOrderRepository;
    private final CustomerRepository customerRepository;
    private final RestaurantRepository restaurantRepository;
    private final RiderRepository riderRepository;
    private final OfferRepository offerRepository;

    @Override
    public FoodOrderResponse createOrder(String idempotencyKey,
                                         FoodOrderRequest request) {
        Optional<FoodOrder> existingOrder =
                foodOrderRepository.findByIdempotencyKey(idempotencyKey);

        if (existingOrder.isPresent()) {
            return mapToResponse(existingOrder.get());
        }

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        Rider rider = riderRepository.findById(request.getRiderId())
                .orElseThrow(() -> new RuntimeException("Rider not found"));

        Offer offer = offerRepository.findById(request.getOfferId())
                .orElseThrow(() -> new RuntimeException("Offer not found"));

        FoodOrder foodOrder = FoodOrder.builder()
                .idempotencyKey(idempotencyKey)
                .customer(customer)
                .restaurant(restaurant)
                .rider(rider)
                .offer(offer)
                .totalAmount(request.getTotalAmount())
                .status(request.getStatus())
                .build();

        foodOrder = foodOrderRepository.save(foodOrder);

        return mapToResponse(foodOrder);
    }

    @Override
    public FoodOrderResponse getOrderById(Long id) {

        FoodOrder foodOrder = foodOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return mapToResponse(foodOrder);
    }

    @Override
    public List<FoodOrderResponse> getAllOrders() {

        return foodOrderRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public FoodOrderResponse updateOrder(Long id, FoodOrderRequest request) {

        FoodOrder foodOrder = foodOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        Rider rider = riderRepository.findById(request.getRiderId())
                .orElseThrow(() -> new RuntimeException("Rider not found"));

        Offer offer = offerRepository.findById(request.getOfferId())
                .orElseThrow(() -> new RuntimeException("Offer not found"));

        foodOrder.setCustomer(customer);
        foodOrder.setRestaurant(restaurant);
        foodOrder.setRider(rider);
        foodOrder.setOffer(offer);
        foodOrder.setTotalAmount(request.getTotalAmount());
        if (!isValidStatusTransition(foodOrder.getStatus(), request.getStatus())) {
            throw new RuntimeException("Invalid order status transition");
        }

        foodOrder.setStatus(request.getStatus());

        foodOrder = foodOrderRepository.save(foodOrder);

        return mapToResponse(foodOrder);
    }

    @Override
    public void deleteOrder(Long id) {
        foodOrderRepository.deleteById(id);
    }

    private boolean isValidStatusTransition(OrderStatus currentStatus,
                                            OrderStatus newStatus) {

        return switch (currentStatus) {
            case PLACED -> newStatus == OrderStatus.ACCEPTED
                    || newStatus == OrderStatus.CANCELLED;

            case ACCEPTED -> newStatus == OrderStatus.READY
                    || newStatus == OrderStatus.CANCELLED;

            case READY -> newStatus == OrderStatus.PICKED_UP;

            case PICKED_UP -> newStatus == OrderStatus.DELIVERED;

            case DELIVERED, CANCELLED -> false;
        };
    }
    @Override
    public FoodOrderResponse dispatchOrder(Long orderId) {

        FoodOrder order = foodOrderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() != OrderStatus.READY) {
            throw new RuntimeException("Order is not ready for dispatch");
        }

        LocalDateTime cutoff = LocalDateTime.now().minusSeconds(60);

        Rider rider = riderRepository.findFirstByAvailableTrue()
                .orElseThrow(() -> new RuntimeException("No rider available"));

        if (rider.getLastSeen() == null || rider.getLastSeen().isBefore(cutoff)) {
            throw new RuntimeException("Rider is offline");
        }

        order.setRider(rider);

        foodOrderRepository.save(order);

        return mapToResponse(order);
    }
    @Override
    public TrackingResponse getOrderTracking(Long orderId) {

        FoodOrder order = foodOrderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        TrackingResponse response = new TrackingResponse();

        response.setOrderId(order.getId());
        response.setStatus(order.getStatus());

        if (order.getRider() != null) {
            response.setRiderName(order.getRider().getName());
            response.setLatitude(order.getRider().getLatitude());
            response.setLongitude(order.getRider().getLongitude());
        }

        response.setEta("10 minutes");

        return response;
    }
    private FoodOrderResponse mapToResponse(FoodOrder foodOrder) {

        FoodOrderResponse response = new FoodOrderResponse();

        response.setId(foodOrder.getId());
        response.setTotalAmount(foodOrder.getTotalAmount());
        response.setStatus(foodOrder.getStatus());

        response.setCustomerName(foodOrder.getCustomer().getName());
        response.setRestaurantName(foodOrder.getRestaurant().getName());
        response.setRiderName(foodOrder.getRider().getName());
        response.setOfferCode(foodOrder.getOffer().getOfferCode());

        return response;
    }
}
