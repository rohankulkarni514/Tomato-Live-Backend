package com.rohan.zomato.controller;

import com.rohan.zomato.dto.request.SupportRequest;
import com.rohan.zomato.dto.response.SupportResponse;
import com.rohan.zomato.service.SupportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/support")
@RequiredArgsConstructor
public class SupportController {

    private final SupportService supportService;

    @PostMapping("/ask")
    public SupportResponse askQuestion(@RequestBody SupportRequest request) {
        return supportService.askQuestion(request);
    }
}
