package com.example.parking.repository;

import com.example.parking.domain.ParkingPass;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingPassRepository extends JpaRepository<ParkingPass, Long> {
    List<ParkingPass> findByVehicleId(Long vehicleId);
}

