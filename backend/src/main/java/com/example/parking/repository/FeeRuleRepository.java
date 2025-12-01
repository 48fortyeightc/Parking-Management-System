package com.example.parking.repository;

import com.example.parking.domain.FeeRule;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeeRuleRepository extends JpaRepository<FeeRule, Long> {
    List<FeeRule> findByLotIdAndStatus(Long lotId, String status);
}

