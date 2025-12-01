package com.example.parking.domain.dto;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class ParkingExitRequest {
    private LocalDateTime exitTime;
}
