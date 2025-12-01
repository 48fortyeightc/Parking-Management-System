package com.example.parking.service;

import com.example.parking.domain.BillingOrder;
import com.example.parking.domain.FeeRule;
import com.example.parking.domain.ParkingRecord;
import com.example.parking.domain.ParkingSpace;
import com.example.parking.domain.Vehicle;
import com.example.parking.domain.dto.ParkingEntryRequest;
import com.example.parking.repository.BillingOrderRepository;
import com.example.parking.repository.ParkingRecordRepository;
import com.example.parking.repository.ParkingSpaceRepository;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class ParkingRecordService {

    private final ParkingRecordRepository parkingRecordRepository;
    private final BillingOrderRepository billingOrderRepository;
    private final FeeRuleService feeRuleService;
    private final ParkingSpaceRepository parkingSpaceRepository;
    private final VehicleService vehicleService;

    public List<ParkingRecord> findAll() {
        return parkingRecordRepository.findAll();
    }

    public ParkingRecord findById(Long id) {
        return parkingRecordRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Parking record not found"));
    }

    @Transactional
    public ParkingRecord createEntry(ParkingEntryRequest request) {
        if (!StringUtils.hasText(request.getPlateNumber())) {
            throw new IllegalArgumentException("plateNumber is required");
        }

        Vehicle vehicle = request.getVehicleId() != null
            ? vehicleService.findById(request.getVehicleId())
            : vehicleService.findOrCreateByPlate(request.getPlateNumber());

        ParkingRecord record = ParkingRecord.builder()
            .lotId(request.getLotId())
            .areaId(request.getAreaId())
            .spaceId(request.getSpaceId())
            .vehicleId(vehicle.getId())
            .plateNumber(request.getPlateNumber())
            .entryTime(LocalDateTime.now())
            .status("IN_PROGRESS")
            .amountPaid(BigDecimal.ZERO)
            .amountDue(BigDecimal.ZERO)
            .build();

        ParkingRecord saved = parkingRecordRepository.save(record);

        // 更新车位状态
        if (request.getSpaceId() != null) {
            parkingSpaceRepository.findById(request.getSpaceId()).ifPresent(space -> {
                space.setStatus("OCCUPIED");
                parkingSpaceRepository.save(space);
            });
        }

        return saved;
    }

    @Transactional
    public ParkingRecord completeRecord(Long recordId, LocalDateTime exitTime) {
        ParkingRecord record = findById(recordId);

        if (record.getExitTime() != null) {
            return record; // 已完成
        }

        LocalDateTime realExit = exitTime != null ? exitTime : LocalDateTime.now();
        if (record.getEntryTime() == null) {
            record.setEntryTime(realExit.minusMinutes(10));
        }

        long minutes = Math.max(0, Duration.between(record.getEntryTime(), realExit).toMinutes());
        record.setExitTime(realExit);
        record.setDurationMinutes(minutes);
        record.setStatus("COMPLETED");

        BigDecimal fee = calculateFee(record);
        record.setAmountDue(fee);

        ParkingRecord saved = parkingRecordRepository.save(record);

        BillingOrder order = billingOrderRepository.findByParkingRecordId(recordId)
            .orElseGet(() -> BillingOrder.builder()
                .parkingRecordId(recordId)
                .orderNo(generateOrderNo())
                .amountPaid(BigDecimal.ZERO)
                .discount(BigDecimal.ZERO)
                .status("UNPAID")
                .build());

        order.setAmountDue(fee);
        if (order.getAmountPaid() != null && order.getAmountPaid().compareTo(fee) >= 0) {
            order.setStatus("PAID");
            order.setPayTime(realExit);
        }
        billingOrderRepository.save(order);

        // 释放车位
        if (record.getSpaceId() != null) {
            parkingSpaceRepository.findById(record.getSpaceId()).ifPresent(space -> {
                space.setStatus("AVAILABLE");
                parkingSpaceRepository.save(space);
            });
        }

        return saved;
    }

    private BigDecimal calculateFee(ParkingRecord record) {
        Optional<FeeRule> ruleOptional = feeRuleService.findActiveRule(record.getLotId());
        if (ruleOptional.isEmpty()) {
            return BigDecimal.ZERO;
        }

        FeeRule rule = ruleOptional.get();
        long minutes = record.getDurationMinutes() != null ? record.getDurationMinutes() : 0;

        BigDecimal amount = rule.getBaseAmount() != null ? rule.getBaseAmount() : BigDecimal.ZERO;
        int baseMinutes = rule.getBaseMinutes() != null ? rule.getBaseMinutes() : 0;
        int unitMinutes = rule.getUnitMinutes() != null && rule.getUnitMinutes() > 0 ? rule.getUnitMinutes() : 60;
        BigDecimal unitAmount = rule.getUnitAmount() != null ? rule.getUnitAmount() : BigDecimal.ZERO;

        if (minutes > baseMinutes) {
            long extraMinutes = minutes - baseMinutes;
            long units = (long) Math.ceil((double) extraMinutes / unitMinutes);
            amount = amount.add(unitAmount.multiply(BigDecimal.valueOf(units)));
        }

        if (rule.getDailyCap() != null && rule.getDailyCap().compareTo(BigDecimal.ZERO) > 0) {
            amount = amount.min(rule.getDailyCap());
        }

        return amount;
    }

    private String generateOrderNo() {
        return "ORD-" + System.currentTimeMillis();
    }
}
