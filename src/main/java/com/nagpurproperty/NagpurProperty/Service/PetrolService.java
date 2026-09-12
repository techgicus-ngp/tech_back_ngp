package com.nagpurproperty.NagpurProperty.Service;

import ch.qos.logback.core.util.Loader;
import com.nagpurproperty.NagpurProperty.DTO.TravelDto.AllEngineerPetrolSummaryDto;
import com.nagpurproperty.NagpurProperty.DTO.TravelDto.CompanyPetrolSpendDto;
import com.nagpurproperty.NagpurProperty.DTO.TravelDto.EngineerDailyTravelDto;
import com.nagpurproperty.NagpurProperty.DTO.TravelDto.EngineerMonthlyTravelSummary;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendance;
import com.nagpurproperty.NagpurProperty.Entity.PetrolRateHistory;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.EngineerAttendanceRepository;
import com.nagpurproperty.NagpurProperty.Repository.EngineerRepository;
import com.nagpurproperty.NagpurProperty.Repository.PetrolRateHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PetrolService {

    private final EngineerRepository engineerRepository;
    private final EngineerAttendanceRepository attendanceRepository;
    private final PetrolRateService petrolRateService;
    private final PetrolRateHistoryRepository petrolRateHistoryRepository;

    // ── Single Engineer Monthly Travel Log ───────────────
    public EngineerMonthlyTravelSummary getEngineerMonthlyTravelLog(
            Long engineerId, int month, int year) {

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Engineer not found: " + engineerId));

        List<EngineerAttendance> attendanceList = attendanceRepository
                .findByEngineerIdAndMonthAndYear(engineerId, month, year);

        // ── Build daily log with rate PER DAY ────────────
        List<EngineerDailyTravelDto> dailyLog = attendanceList.stream()
                .map(a -> {
                    double km = 0.0;
                    if (a.getManualBikeReadingOut() != null
                            && a.getManualBikeReadingIn() != null
                            && a.getManualBikeReadingOut() > a.getManualBikeReadingIn()) {
                        km = a.getManualBikeReadingOut() - a.getManualBikeReadingIn();
                    }

                    // ── Get rate for THIS specific day ────
                    BigDecimal rateForDay = petrolRateHistoryRepository
                            .findRateByDate(a.getAttendanceDate())
                            .map(PetrolRateHistory::getRatePerKm)
                            .orElse(new BigDecimal("5.00")); // fallback

                    BigDecimal petrolAmount = rateForDay
                            .multiply(BigDecimal.valueOf(km))
                            .setScale(2, RoundingMode.HALF_UP);

                    return new EngineerDailyTravelDto(
                            a.getAttendanceDate(),
                            a.getManualBikeReadingIn(),
                            a.getManualBikeReadingOut(),
                            km,
                            rateForDay,       // ← show which rate was used that day
                            petrolAmount
                    );
                })
                .collect(Collectors.toList());

        // ── Total km and total petrol ─────────────────────
        double totalKm = dailyLog.stream()
                .mapToDouble(EngineerDailyTravelDto::getKmTravelled)
                .sum();

        BigDecimal totalPetrolAmount = dailyLog.stream()
                .map(EngineerDailyTravelDto::getPetrolAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new EngineerMonthlyTravelSummary(
                engineerId,
                engineer.getName(),
                month,
                year,
                dailyLog,
                totalKm,
                totalPetrolAmount   // no single rate — each day has its own
        );
    }

    public List<AllEngineerPetrolSummaryDto> getAllEngineersPetrolSummary(
            int month, int year) {

        LocalDate startDate = LocalDate.of(year,month,1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());

        List<Engineer> engineers = engineerRepository.findAllEngineersActiveInMonth(startDate,endDate);

        return engineers.stream()
                .map(engineer -> {

                    List<EngineerAttendance> attendanceList = attendanceRepository
                            .findByEngineerIdAndMonthAndYear(engineer.getId(), month, year);

                    // ── Per day calculation ───────────────
                    double totalKm = 0.0;
                    BigDecimal totalPetrolAmount = BigDecimal.ZERO;

                    for (EngineerAttendance a : attendanceList) {

                        if (a.getManualBikeReadingOut() == null
                                || a.getManualBikeReadingIn() == null
                                || a.getManualBikeReadingOut() <= a.getManualBikeReadingIn()) {
                            continue; // skip invalid
                        }

                        double km = a.getManualBikeReadingOut() - a.getManualBikeReadingIn();

                        // Rate for THIS specific day
                        BigDecimal rateForDay = petrolRateHistoryRepository
                                .findRateByDate(a.getAttendanceDate())
                                .map(PetrolRateHistory::getRatePerKm)
                                .orElse(new BigDecimal("5.00"));

                        BigDecimal petrolForDay = rateForDay
                                .multiply(BigDecimal.valueOf(km))
                                .setScale(2, RoundingMode.HALF_UP);

                        totalKm += km;
                        totalPetrolAmount = totalPetrolAmount.add(petrolForDay);
                    }

                    return new AllEngineerPetrolSummaryDto(
                            engineer.getId(),
                            engineer.getName(),
                            totalKm,
                            totalPetrolAmount  // ← correct amount now
                    );
                })
                .collect(Collectors.toList());
    }

    // ── 3. Company Total Petrol Spend ─────────────────────
    public CompanyPetrolSpendDto getCompanyPetrolSpend(int month, int year) {

        List<AllEngineerPetrolSummaryDto> allSummaries =
                getAllEngineersPetrolSummary(month, year);

        double totalKm = allSummaries.stream()
                .mapToDouble(AllEngineerPetrolSummaryDto::getTotalKmTravelled)
                .sum();

        BigDecimal totalSpend = allSummaries.stream()
                .map(AllEngineerPetrolSummaryDto::getTotalPetrolAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int totalEngineers = (int) allSummaries.stream()
                .filter(s -> s.getTotalKmTravelled() > 0)
                .count();

        return new CompanyPetrolSpendDto(
                month,
                year,
                totalKm,
                totalSpend,
                totalEngineers
        );
    }
}
