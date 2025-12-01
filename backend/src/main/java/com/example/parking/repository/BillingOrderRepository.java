package com.example.parking.repository;

import com.example.parking.domain.BillingOrder;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillingOrderRepository extends JpaRepository<BillingOrder, Long> {
    Optional<BillingOrder> findByParkingRecordId(Long parkingRecordId);
}

