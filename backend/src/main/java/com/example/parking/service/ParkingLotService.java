package com.example.parking.service;

import com.example.parking.domain.ParkingLot;
import com.example.parking.repository.ParkingLotRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ParkingLotService {

    private final ParkingLotRepository parkingLotRepository;

    public List<ParkingLot> findAll() {
        return parkingLotRepository.findAll();
    }

    public ParkingLot findById(Long id) {
        return parkingLotRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Parking lot not found"));
    }

    public ParkingLot save(ParkingLot lot) {
        return parkingLotRepository.save(lot);
    }

    public void delete(Long id) {
        parkingLotRepository.deleteById(id);
    }
}
