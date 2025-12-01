package com.example.parking.repository;

import com.example.parking.domain.SysConfig;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SysConfigRepository extends JpaRepository<SysConfig, Long> {
    Optional<SysConfig> findByConfigKey(String configKey);
}

