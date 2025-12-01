package com.example.parking.domain.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class PaymentRequest {

    @NotNull
    private Long orderId;

    @NotNull
    private BigDecimal amount;

    private String payType;

    private String operatorName;
}
