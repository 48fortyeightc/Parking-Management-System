package com.example.parking.controller;

import com.example.parking.domain.ParkingArea;
import com.example.parking.domain.dto.ApiResponse;
import com.example.parking.service.ParkingAreaService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/parking-areas")
@RequiredArgsConstructor
public class ParkingAreaController {

    private final ParkingAreaService parkingAreaService;

    @GetMapping
    public ApiResponse<List<ParkingArea>> list(@RequestParam(value = "lotId", required = false) Long lotId) {
        List<ParkingArea> data = lotId != null ? parkingAreaService.findByLotId(lotId) : parkingAreaService.findAll();
        return ApiResponse.success(data);
    }

    @GetMapping("/{id}")
    public ApiResponse<ParkingArea> detail(@PathVariable Long id) {
        return ApiResponse.success(parkingAreaService.findById(id));
    }

    @PostMapping
    public ApiResponse<ParkingArea> create(@Valid @RequestBody ParkingArea area) {
        area.setId(null);
        return ApiResponse.success(parkingAreaService.save(area));
    }

    @PutMapping("/{id}")
    public ApiResponse<ParkingArea> update(@PathVariable Long id, @Valid @RequestBody ParkingArea area) {
        area.setId(id);
        return ApiResponse.success(parkingAreaService.save(area));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        parkingAreaService.delete(id);
        return ApiResponse.success();
    }
}
