package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.Entity.PetrolRateHistory;
import com.nagpurproperty.NagpurProperty.Repository.PetrolRateHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PetrolRateService {

    private final PetrolRateHistoryRepository petrolRateHistoryRepository;

    @Transactional
    public PetrolRateHistory updatePetrolRatePerKm(
            BigDecimal newRate,
            String changedBy,
            String remark) {

        LocalDate today = LocalDate.now();

        // Step 1 — Close the current active rate
        petrolRateHistoryRepository.findByEffectiveToIsNull()
                .ifPresent(current -> {
                    current.setEffectiveTo(today.minusDays(1)); // close yesterday
                    petrolRateHistoryRepository.save(current);
                    log.info("Closed old petrol rate ₹{} effective till {}",
                            current.getRatePerKm(), current.getEffectiveTo());
                });

        // Step 2 — Create new active rate
        PetrolRateHistory newHistory = new PetrolRateHistory();
        newHistory.setRatePerKm(newRate);
        newHistory.setEffectiveFrom(today);
        newHistory.setEffectiveTo(null);        // null = currently active
        newHistory.setChangedBy(changedBy);
        newHistory.setRemark(remark);

        PetrolRateHistory saved = petrolRateHistoryRepository.save(newHistory);
        log.info("New petrol rate ₹{} active from {} by {}", newRate, today, changedBy);

        return saved;
    }

    // Get current active rate
    public BigDecimal getCurrentRatePerKm() {
        return petrolRateHistoryRepository
                .findByEffectiveToIsNull()
                .map(PetrolRateHistory::getRatePerKm)
                .orElse(new BigDecimal("5.00")); // fallback
    }



    // Get full history (admin view)
    public List<PetrolRateHistory> getPerKmRateHistory() {
        return petrolRateHistoryRepository.findAllByOrderByEffectiveFromDesc();
    }
}
