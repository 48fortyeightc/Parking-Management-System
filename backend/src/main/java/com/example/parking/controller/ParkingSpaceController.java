package com.example.parking.controller;

import com.example.parking.domain.ParkingSpace;
import com.example.parking.domain.dto.ApiResponse;
import com.example.parking.service.ParkingSpaceService;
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
@RequestMapping("/api/parking-spaces")
@RequiredArgsConstructor
public class ParkingSpaceController {

    private final ParkingSpaceService parkingSpaceService;

    @GetMapping
    public ApiResponse<List<ParkingSpace>> list(@RequestParam(value = "areaId", required = false) Long areaId) {
        List<ParkingSpace> data = areaId != null ? parkingSpaceService.findByAreaId(areaId) : parkingSpaceService.findAll();
        return ApiResponse.success(data);
    }

    @GetMapping("/{id}")
    public ApiResponse<ParkingSpace> detail(@PathVariable Long id) {
        return ApiResponse.success(parkingSpaceService.findById(id));
    }

    @PostMapping
    public ApiResponse<ParkingSpace> create(@Valid @RequestBody ParkingSpace space) {
        space.setId(null);
        return ApiResponse.success(parkingSpaceService.save(space));
    }

    @PutMapping("/{id}")
    public ApiResponse<ParkingSpace> update(@PathVariable Long id, @Valid @RequestBody ParkingSpace space) {
        space.setId(id);
        return ApiResponse.success(parkingSpaceService.save(space));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        parkingSpaceService.delete(id);
        return ApiResponse.success();
    }
}
