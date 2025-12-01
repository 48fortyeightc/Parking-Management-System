package com.example.parking.controller;

import com.example.parking.domain.BillingOrder;
import com.example.parking.domain.dto.ApiResponse;
import com.example.parking.service.BillingOrderService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class BillingOrderController {

    private final BillingOrderService billingOrderService;

    @GetMapping
    public ApiResponse<List<BillingOrder>> list() {
        return ApiResponse.success(billingOrderService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<BillingOrder> detail(@PathVariable Long id) {
        return ApiResponse.success(billingOrderService.findById(id));
    }
}
