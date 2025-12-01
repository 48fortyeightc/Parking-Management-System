package com.example.parking.service;

import com.example.parking.domain.ParkingSpace;
import com.example.parking.repository.ParkingSpaceRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ParkingSpaceService {

    private final ParkingSpaceRepository parkingSpaceRepository;

    public List<ParkingSpace> findAll() {
        return parkingSpaceRepository.findAll();
    }

    public List<ParkingSpace> findByAreaId(Long areaId) {
        return parkingSpaceRepository.findByAreaId(areaId);
    }

    public ParkingSpace findById(Long id) {
        return parkingSpaceRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Parking space not found"));
    }

    public ParkingSpace save(ParkingSpace space) {
        return parkingSpaceRepository.save(space);
    }

    public void delete(Long id) {
        parkingSpaceRepository.deleteById(id);
    }
}
