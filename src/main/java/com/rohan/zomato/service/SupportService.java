package com.rohan.zomato.service;

import com.rohan.zomato.dto.request.SupportRequest;
import com.rohan.zomato.dto.response.SupportResponse;

public interface SupportService {

    SupportResponse askQuestion(SupportRequest request);

}
