package com.example.parking.repository;

import com.example.parking.domain.ParkingLot;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingLotRepository extends JpaRepository<ParkingLot, Long> {
    Optional<ParkingLot> findByCode(String code);
}

