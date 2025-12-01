package com.example.parking.controller;

import com.example.parking.domain.ParkingLot;
import com.example.parking.domain.dto.ApiResponse;
import com.example.parking.service.ParkingLotService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/parking-lots")
@RequiredArgsConstructor
public class ParkingLotController {

    private final ParkingLotService parkingLotService;

    @GetMapping
    public ApiResponse<List<ParkingLot>> list() {
        return ApiResponse.success(parkingLotService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<ParkingLot> detail(@PathVariable Long id) {
        return ApiResponse.success(parkingLotService.findById(id));
    }

    @PostMapping
    public ApiResponse<ParkingLot> create(@Valid @RequestBody ParkingLot lot) {
        lot.setId(null);
        return ApiResponse.success(parkingLotService.save(lot));
    }

    @PutMapping("/{id}")
    public ApiResponse<ParkingLot> update(@PathVariable Long id, @Valid @RequestBody ParkingLot lot) {
        lot.setId(id);
        return ApiResponse.success(parkingLotService.save(lot));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        parkingLotService.delete(id);
        return ApiResponse.success();
    }
}
