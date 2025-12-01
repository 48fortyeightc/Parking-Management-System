package com.example.parking.controller;

import com.example.parking.domain.PaymentRecord;
import com.example.parking.domain.dto.ApiResponse;
import com.example.parking.domain.dto.PaymentRequest;
import com.example.parking.repository.PaymentRecordRepository;
import com.example.parking.service.PaymentService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final PaymentRecordRepository paymentRecordRepository;

    @GetMapping
    public ApiResponse<List<PaymentRecord>> list() {
        return ApiResponse.success(paymentRecordRepository.findAll());
    }

    @PostMapping
    public ApiResponse<PaymentRecord> create(@Valid @RequestBody PaymentRequest request) {
        return ApiResponse.success(paymentService.createPayment(request));
    }
}
