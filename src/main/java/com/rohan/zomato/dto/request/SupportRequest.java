package com.rohan.zomato.dto.request;

import lombok.Data;

@Data
public class SupportRequest {

    private Long orderId;

    private String question;
}
