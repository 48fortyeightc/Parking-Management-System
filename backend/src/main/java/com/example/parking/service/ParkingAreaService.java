package com.example.parking.service;

import com.example.parking.domain.ParkingArea;
import com.example.parking.repository.ParkingAreaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ParkingAreaService {

    private final ParkingAreaRepository parkingAreaRepository;

    public List<ParkingArea> findAll() {
        return parkingAreaRepository.findAll();
    }

    public List<ParkingArea> findByLotId(Long lotId) {
        return parkingAreaRepository.findByLotId(lotId);
    }

    public ParkingArea findById(Long id) {
        return parkingAreaRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Parking area not found"));
    }

    public ParkingArea save(ParkingArea area) {
        return parkingAreaRepository.save(area);
    }

    public void delete(Long id) {
        parkingAreaRepository.deleteById(id);
    }
}
