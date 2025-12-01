package com.example.parking.service;

import com.example.parking.domain.Vehicle;
import com.example.parking.repository.VehicleRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public List<Vehicle> findAll() {
        return vehicleRepository.findAll();
    }

    public Vehicle findById(Long id) {
        return vehicleRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));
    }

    public Vehicle findOrCreateByPlate(String plateNumber) {
        return vehicleRepository.findByPlateNumber(plateNumber)
            .orElseGet(() -> vehicleRepository.save(Vehicle.builder()
                .plateNumber(plateNumber)
                .build()));
    }

    public Vehicle save(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public void delete(Long id) {
        vehicleRepository.deleteById(id);
    }
}
