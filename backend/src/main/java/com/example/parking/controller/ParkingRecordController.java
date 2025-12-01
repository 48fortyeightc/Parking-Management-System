package com.example.parking.controller;

import com.example.parking.domain.ParkingRecord;
import com.example.parking.domain.dto.ApiResponse;
import com.example.parking.domain.dto.ParkingEntryRequest;
import com.example.parking.domain.dto.ParkingExitRequest;
import com.example.parking.service.ParkingRecordService;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/parking-records")
@RequiredArgsConstructor
public class ParkingRecordController {

    private final ParkingRecordService parkingRecordService;

    @GetMapping
    public ApiResponse<List<ParkingRecord>> list(@RequestParam(value = "status", required = false) String status) {
        List<ParkingRecord> all = parkingRecordService.findAll();
        if (status != null) {
            all = all.stream()
                .filter(r -> status.equalsIgnoreCase(r.getStatus()))
                .collect(Collectors.toList());
        }
        return ApiResponse.success(all);
    }

    @GetMapping("/{id}")
    public ApiResponse<ParkingRecord> detail(@PathVariable Long id) {
        return ApiResponse.success(parkingRecordService.findById(id));
    }

    @PostMapping("/entry")
    public ApiResponse<ParkingRecord> entry(@Valid @RequestBody ParkingEntryRequest request) {
        return ApiResponse.success(parkingRecordService.createEntry(request));
    }

    @PostMapping("/{id}/exit")
    public ApiResponse<ParkingRecord> exit(@PathVariable Long id, @RequestBody ParkingExitRequest request) {
        LocalDateTime exitTime = request != null ? request.getExitTime() : null;
        return ApiResponse.success(parkingRecordService.completeRecord(id, exitTime));
    }
}
