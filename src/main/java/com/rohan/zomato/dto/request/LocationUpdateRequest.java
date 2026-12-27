package com.rohan.zomato.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LocationUpdateRequest {

    private Double latitude;
    private Double longitude;
}