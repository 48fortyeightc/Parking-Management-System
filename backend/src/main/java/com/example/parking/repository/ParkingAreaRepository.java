package com.example.parking.repository;

import com.example.parking.domain.ParkingArea;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingAreaRepository extends JpaRepository<ParkingArea, Long> {
    List<ParkingArea> findByLotId(Long lotId);
}

