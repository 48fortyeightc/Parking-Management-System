package com.example.parking.controller;

import com.example.parking.domain.Vehicle;
import com.example.parking.domain.dto.ApiResponse;
import com.example.parking.service.VehicleService;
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
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @GetMapping
    public ApiResponse<List<Vehicle>> list() {
        return ApiResponse.success(vehicleService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Vehicle> detail(@PathVariable Long id) {
        return ApiResponse.success(vehicleService.findById(id));
    }

    @PostMapping
    public ApiResponse<Vehicle> create(@Valid @RequestBody Vehicle vehicle) {
        vehicle.setId(null);
        return ApiResponse.success(vehicleService.save(vehicle));
    }

    @PutMapping("/{id}")
    public ApiResponse<Vehicle> update(@PathVariable Long id, @Valid @RequestBody Vehicle vehicle) {
        vehicle.setId(id);
        return ApiResponse.success(vehicleService.save(vehicle));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        vehicleService.delete(id);
        return ApiResponse.success();
    }
}
