package com.rohan.zomato.dto.response;

import lombok.Data;



import lombok.Data;

@Data
public class RestaurantResponse {

    private Long id;
    private String name;
    private String address;
    private String phone;
}
