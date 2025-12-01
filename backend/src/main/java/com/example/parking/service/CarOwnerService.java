package com.example.parking.service;

import com.example.parking.domain.CarOwner;
import com.example.parking.repository.CarOwnerRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CarOwnerService {

    private final CarOwnerRepository carOwnerRepository;

    public List<CarOwner> findAll() {
        return carOwnerRepository.findAll();
    }

    public CarOwner findById(Long id) {
        return carOwnerRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Car owner not found"));
    }

    public CarOwner save(CarOwner owner) {
        return carOwnerRepository.save(owner);
    }

    public void delete(Long id) {
        carOwnerRepository.deleteById(id);
    }
}
