package com.example.parking.controller;

import com.example.parking.domain.FeeRule;
import com.example.parking.domain.dto.ApiResponse;
import com.example.parking.service.FeeRuleService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fee-rules")
@RequiredArgsConstructor
public class FeeRuleController {

    private final FeeRuleService feeRuleService;

    @GetMapping
    public ApiResponse<List<FeeRule>> list() {
        return ApiResponse.success(feeRuleService.findAll());
    }

    @PostMapping
    public ApiResponse<FeeRule> create(@Valid @RequestBody FeeRule rule) {
        rule.setId(null);
        return ApiResponse.success(feeRuleService.save(rule));
    }

    @PutMapping("/{id}")
    public ApiResponse<FeeRule> update(@PathVariable Long id, @Valid @RequestBody FeeRule rule) {
        rule.setId(id);
        return ApiResponse.success(feeRuleService.save(rule));
    }
}
