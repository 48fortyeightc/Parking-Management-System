package com.example.parking.controller;

import com.example.parking.domain.CarOwner;
import com.example.parking.domain.dto.ApiResponse;
import com.example.parking.service.CarOwnerService;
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
@RequestMapping("/api/car-owners")
@RequiredArgsConstructor
public class CarOwnerController {

    private final CarOwnerService carOwnerService;

    @GetMapping
    public ApiResponse<List<CarOwner>> list() {
        return ApiResponse.success(carOwnerService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<CarOwner> detail(@PathVariable Long id) {
        return ApiResponse.success(carOwnerService.findById(id));
    }

    @PostMapping
    public ApiResponse<CarOwner> create(@Valid @RequestBody CarOwner owner) {
        owner.setId(null);
        return ApiResponse.success(carOwnerService.save(owner));
    }

    @PutMapping("/{id}")
    public ApiResponse<CarOwner> update(@PathVariable Long id, @Valid @RequestBody CarOwner owner) {
        owner.setId(id);
        return ApiResponse.success(carOwnerService.save(owner));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        carOwnerService.delete(id);
        return ApiResponse.success();
    }
}
