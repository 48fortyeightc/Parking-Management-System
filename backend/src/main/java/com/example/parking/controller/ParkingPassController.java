package com.example.parking.controller;

import com.example.parking.domain.ParkingPass;
import com.example.parking.domain.dto.ApiResponse;
import com.example.parking.service.ParkingPassService;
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
@RequestMapping("/api/passes")
@RequiredArgsConstructor
public class ParkingPassController {

    private final ParkingPassService parkingPassService;

    @GetMapping
    public ApiResponse<List<ParkingPass>> list(@RequestParam(value = "vehicleId", required = false) Long vehicleId) {
        List<ParkingPass> data = vehicleId != null
            ? parkingPassService.findByVehicleId(vehicleId)
            : parkingPassService.findAll();
        return ApiResponse.success(data);
    }

    @GetMapping("/{id}")
    public ApiResponse<ParkingPass> detail(@PathVariable Long id) {
        return ApiResponse.success(parkingPassService.findById(id));
    }

    @PostMapping
    public ApiResponse<ParkingPass> create(@Valid @RequestBody ParkingPass pass) {
        pass.setId(null);
        return ApiResponse.success(parkingPassService.save(pass));
    }

    @PutMapping("/{id}")
    public ApiResponse<ParkingPass> update(@PathVariable Long id, @Valid @RequestBody ParkingPass pass) {
        pass.setId(id);
        return ApiResponse.success(parkingPassService.save(pass));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        parkingPassService.delete(id);
        return ApiResponse.success();
    }
}
