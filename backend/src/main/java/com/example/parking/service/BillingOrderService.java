package com.example.parking.service;

import com.example.parking.domain.BillingOrder;
import com.example.parking.repository.BillingOrderRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BillingOrderService {

    private final BillingOrderRepository billingOrderRepository;

    public List<BillingOrder> findAll() {
        return billingOrderRepository.findAll();
    }

    public BillingOrder findById(Long id) {
        return billingOrderRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Order not found"));
    }
}
