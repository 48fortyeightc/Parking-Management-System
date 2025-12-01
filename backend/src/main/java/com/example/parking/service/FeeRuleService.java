package com.example.parking.service;

import com.example.parking.domain.FeeRule;
import com.example.parking.repository.FeeRuleRepository;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeeRuleService {

    private final FeeRuleRepository feeRuleRepository;

    public List<FeeRule> findAll() {
        return feeRuleRepository.findAll();
    }

    public FeeRule save(FeeRule rule) {
        return feeRuleRepository.save(rule);
    }

    public Optional<FeeRule> findActiveRule(Long lotId) {
        List<FeeRule> rules = feeRuleRepository.findByLotIdAndStatus(lotId, "ENABLED");
        return rules.stream()
            .max(Comparator.comparing(FeeRule::getUpdatedAt, Comparator.nullsLast(Comparator.naturalOrder())));
    }
}
