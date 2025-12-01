package com.example.parking.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ParkingEntryRequest {

    @NotBlank
    private String plateNumber;

    @NotNull
    private Long lotId;

    private Long areaId;

    private Long spaceId;

    private Long vehicleId;
}
