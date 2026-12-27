package com.rohan.zomato.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RiderRequest {

    @NotBlank(message = "Rider name is required")
    private String name;

    @NotBlank(message = "Phone is required")
    private String phone;

    @NotBlank(message = "Vehicle number is required")
    private String vehicleNumber;
}
