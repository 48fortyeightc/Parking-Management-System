package com.example.parking.service;

import com.example.parking.domain.BillingOrder;
import com.example.parking.domain.PaymentRecord;
import com.example.parking.domain.dto.PaymentRequest;
import com.example.parking.repository.BillingOrderRepository;
import com.example.parking.repository.PaymentRecordRepository;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final BillingOrderRepository billingOrderRepository;
    private final PaymentRecordRepository paymentRecordRepository;

    @Transactional
    public PaymentRecord createPayment(PaymentRequest request) {
        BillingOrder order = billingOrderRepository.findById(request.getOrderId())
            .orElseThrow(() -> new IllegalArgumentException("Billing order not found"));

        PaymentRecord record = PaymentRecord.builder()
            .orderId(order.getId())
            .payType(request.getPayType())
            .amount(request.getAmount())
            .payTime(LocalDateTime.now())
            .operatorName(request.getOperatorName())
            .build();

        PaymentRecord saved = paymentRecordRepository.save(record);

        BigDecimal newPaid = (order.getAmountPaid() == null ? BigDecimal.ZERO : order.getAmountPaid())
            .add(request.getAmount());
        order.setAmountPaid(newPaid);
        if (order.getAmountDue() != null && newPaid.compareTo(order.getAmountDue()) >= 0) {
            order.setStatus("PAID");
            order.setPayTime(record.getPayTime());
        } else {
            order.setStatus("PARTIAL");
        }
        billingOrderRepository.save(order);
        return saved;
    }
}
