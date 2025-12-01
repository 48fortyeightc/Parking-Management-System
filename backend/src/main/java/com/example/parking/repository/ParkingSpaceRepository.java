package com.example.parking.repository;

import com.example.parking.domain.ParkingSpace;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingSpaceRepository extends JpaRepository<ParkingSpace, Long> {
    List<ParkingSpace> findByAreaId(Long areaId);
}

