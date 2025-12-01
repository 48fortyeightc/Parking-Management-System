package com.example.parking.service;

import com.example.parking.domain.ParkingPass;
import com.example.parking.repository.ParkingPassRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ParkingPassService {

    private final ParkingPassRepository parkingPassRepository;

    public List<ParkingPass> findAll() {
        return parkingPassRepository.findAll();
    }

    public ParkingPass findById(Long id) {
        return parkingPassRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Pass not found"));
    }

    public List<ParkingPass> findByVehicleId(Long vehicleId) {
        return parkingPassRepository.findByVehicleId(vehicleId);
    }

    public ParkingPass save(ParkingPass pass) {
        return parkingPassRepository.save(pass);
    }

    public void delete(Long id) {
        parkingPassRepository.deleteById(id);
    }
}
