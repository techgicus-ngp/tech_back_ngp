package com.nagpurproperty.NagpurProperty.Service;




import com.nagpurproperty.NagpurProperty.DTO.EngineerPaymentDto.EditPaymentRequest;
import com.nagpurproperty.NagpurProperty.DTO.EngineerPaymentDto.PaymentGenerateRequest;
import com.nagpurproperty.NagpurProperty.DTO.EngineerPaymentDto.PaymentResponse;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Exception.BusinessException;
import com.nagpurproperty.NagpurProperty.Exception.DuplicateRecordException;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class EngineerPaymentService {

    private final EngineerRepository engineerRepository;
    private final EngineerAttendanceRepository attendanceRepository;
    private final EngineerAdvanceRequestRepository advanceRepository;
    private final WelfareTransactionRepository welfareTransactionRepository;
    private final EngineerPaymentRecordRepository paymentRecordRepository;
    private final PetrolRateService petrolRateService;
    private final PetrolRateHistoryRepository petrolRateHistoryRepository;


//    // ✅ Generate payment for single engineer
//    @Transactional
//    public PaymentResponse generatePayment(PaymentGenerateRequest request) {
//
//        Engineer engineer = engineerRepository.findById(request.getEngineerId())
//                .orElseThrow(() -> new ResourceNotFoundException("Engineer not found"));
//
//        // Check if payment already generated for this month
//        boolean alreadyGenerated = paymentRecordRepository
//                .existsByEngineerIdAndPaymentMonthAndPaymentYear(
//                        engineer.getId(), request.getMonth(), request.getYear());
//
//        if (alreadyGenerated) {
//            throw new RuntimeException("Payment already generated for " +
//                    request.getMonth() + "/" + request.getYear());
//        }
//
//        return processPayment(engineer, request.getMonth(), request.getYear());
//    }


    // ✅ Generate payment for ALL engineers (bulk - run on 1st of month)
    @Transactional
    public List<PaymentResponse> generatePaymentForAll(Integer month, Integer year) {

        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());

        List<Engineer> engineers = engineerRepository.findAllEngineersActiveInMonth(startDate,endDate);
        List<PaymentResponse> responses = new ArrayList<>();

        for (Engineer engineer : engineers) {
            try {
                boolean alreadyGenerated = paymentRecordRepository
                        .existsByEngineerIdAndPaymentMonthAndPaymentYear(
                                engineer.getId(), month, year);
                if (!alreadyGenerated) {
                    responses.add(processPayment(engineer, month, year));
                }
            } catch (Exception e) {
                // log and continue for other engineers
                System.err.println("Payment failed for engineer: " + engineer.getId() + " - " + e.getMessage());
            }
        }
        return responses;
    }

    // ✅ Core payment logic
    private PaymentResponse processPayment(Engineer engineer, Integer month, Integer year) {

        BigDecimal basicSalary = engineer.getSalaryPerMonth();

        // ─────────────────────────────────────────
        // STEP 1: Get Attendance for the month
        // ─────────────────────────────────────────
        List<EngineerAttendance> attendanceList = attendanceRepository
                .findByEngineerIdAndMonthAndYear(engineer.getId(), month, year);

        int totalWorkingDays = getWorkingDaysInMonth(month, year);

        int presentDays = (int) attendanceList.stream()
                .filter(a -> a.getAttendanceStatus() == EngineerAttendance.EngineerAttendanceStatus.PRESENT)
                .count();

        int absentDays = (int)attendanceList.stream()
                .filter(a-> a.getAttendanceStatus()== EngineerAttendance.EngineerAttendanceStatus.ABSENT)
                .count();

        int halfDays =  (int)attendanceList.stream()
                .filter(a-> a.getAttendanceStatus()== EngineerAttendance.EngineerAttendanceStatus.HALF_DAY)
                .count();

        int lateDays =  (int)attendanceList.stream()
                .filter(a-> a.getAttendanceStatus()== EngineerAttendance.EngineerAttendanceStatus.LATE)
                .count();

// ─────────────────────────────────────────
        // STEP 2: Calculate Per Day Salary
        // ─────────────────────────────────────────
        BigDecimal perDaySalary = basicSalary
                .divide(BigDecimal.valueOf(totalWorkingDays), 2, RoundingMode.HALF_UP);

        // ─────────────────────────────────────────
        // STEP 3: Absent Deduction
        // ─────────────────────────────────────────
        BigDecimal absentDeduction = perDaySalary
                .multiply(BigDecimal.valueOf(absentDays));


        // ─────────────────────────────────────────
        // STEP 4: Half Deduction
        //
        BigDecimal halfDayRate = perDaySalary.divide(
                BigDecimal.valueOf(2),
                2,
                RoundingMode.HALF_UP
        );

        BigDecimal halfDaysDeduction = halfDayRate.multiply(
                BigDecimal.valueOf(halfDays)
        );

        // ─────────────────────────────────────────
        // STEP 5: late Deduction
        //
        int halfDaysFromLate = lateDays / 3; // Integer division

        BigDecimal lateDeduction = perDaySalary
                .multiply(BigDecimal.valueOf(halfDaysFromLate))
                .divide(BigDecimal.valueOf(2), 2, RoundingMode.HALF_UP);



        // ─────────────────────────────────────────
        // STEP 5: Advance Deduction
        // ─────────────────────────────────────────
        BigDecimal advanceDeduction = getAdvanceDeduction(engineer);

        // ─────────────────────────────────────────
        // STEP 6: Welfare Deduction
        // ─────────────────────────────────────────
        BigDecimal welfareDeduction = getWelfareDeduction(engineer, month, year);

//        // ─────────────────────────────────────────
//        // STEP 7: Calculate Final Pay
//        // ─────────────────────────────────────────
//        BigDecimal grossPay = basicSalary.add(overtimeAmount);


        double totalKm = 0.0;
        BigDecimal totalPetrolAllowance = BigDecimal.ZERO;

        for (EngineerAttendance a : attendanceList) {

            if (a.getManualBikeReadingOut() == null
                    || a.getManualBikeReadingIn() == null
                    || a.getManualBikeReadingOut() <= a.getManualBikeReadingIn()) {
                continue; // skip invalid readings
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
            totalPetrolAllowance = totalPetrolAllowance.add(petrolForDay);
        }


        BigDecimal totalDeduction = absentDeduction
                .add(halfDaysDeduction)
                .add(lateDeduction)
                .add(advanceDeduction)
                .add(welfareDeduction);


        BigDecimal netPay = basicSalary.add(totalPetrolAllowance).subtract(totalDeduction);

//        // Ensure netPay is not negative
//        if (netPay.compareTo(BigDecimal.ZERO) < 0) {
//            netPay = BigDecimal.ZERO;
//        }

        // ─────────────────────────────────────────
        // STEP 8: Save Payment Record
        // ─────────────────────────────────────────
        EngineerPaymentRecord record = new EngineerPaymentRecord();
        record.setEngineer(engineer);
        record.setPaymentMonth(month);
        record.setPaymentYear(year);
        record.setBasicSalary(basicSalary);
        record.setPetrolAllowance(totalPetrolAllowance);
        record.setAbsentDeduction(absentDeduction);
        record.setHalfDayDeduction(halfDaysDeduction);
        record.setLateDayDeduction(lateDeduction);
        record.setAdvanceDeduction(advanceDeduction);
        record.setWelfareDeduction(welfareDeduction);
        record.setTotalDeduction(totalDeduction);
        record.setNetPay(netPay);
        record.setOriginalNetPay(netPay);
        record.setTotalWorkingDays(totalWorkingDays);
        record.setPresentDays(presentDays);
        record.setAbsentDays(absentDays);
        record.setHalfDays(halfDays);
        record.setLateDays(lateDays);
        record.setTotalKmTravelled(totalKm);
        record.setStatus(EngineerPaymentRecord.PaymentStatus.GENERATED);
        record.setGeneratedDate(LocalDate.now());

        EngineerPaymentRecord saved = paymentRecordRepository.save(record);

        // ─────────────────────────────────────────
        // STEP 9: Create Welfare Transaction (CREDIT)
        // ─────────────────────────────────────────
        if (welfareDeduction.compareTo(BigDecimal.ZERO) > 0) {
            createWelfareTransaction(engineer, welfareDeduction);
        }

        return mapToResponse(saved, engineer);
    }

    // ─────────────────────────────────────────
    // HELPER: Get advance deduction for month
    // ─────────────────────────────────────────
    private BigDecimal getAdvanceDeduction(Engineer engineer) {
        // Get pending advance amount for this engineer
        // You can configure monthly EMI or deduct full pending amount
        return advanceRepository
                .findPendingAdvanceAmount(engineer.getId())
                .orElse(BigDecimal.ZERO);
    }

    // ─────────────────────────────────────────
    // HELPER: Get welfare deduction for month
    // ─────────────────────────────────────────
    private BigDecimal getWelfareDeduction(Engineer engineer, Integer month, Integer year) {
        // Monthly fixed welfare deduction from engineer profile
        return engineer.getMonthlyWelfareDeduction() != null
                ? engineer.getMonthlyWelfareDeduction()
                : BigDecimal.ZERO;
    }

    // ─────────────────────────────────────────
    // HELPER: Create welfare transaction on deduction
    // ─────────────────────────────────────────
    private void createWelfareTransaction(Engineer engineer, BigDecimal deductionAmount) {
        BigDecimal balanceBefore = engineer.getWelfareBalance();
        BigDecimal balanceAfter = balanceBefore.add(deductionAmount);

        WelfareTransaction transaction = new WelfareTransaction();
        transaction.setEngineer(engineer);
        transaction.setTransactionType(WelfareTransaction.TransactionType.CREDIT);
        transaction.setAmount(deductionAmount);
        transaction.setBalanceBefore(balanceBefore);
        transaction.setBalanceAfter(balanceAfter);
        transaction.setRemark("Monthly welfare deduction from salary");
        transaction.setTransactionDate(LocalDate.now());

        welfareTransactionRepository.save(transaction);
        // Update welfare balance
        engineer.setWelfareBalance(balanceAfter);
        engineerRepository.save(engineer);
    }

    // ─────────────────────────────────────────
    // HELPER: Get working days in month
    // ─────────────────────────────────────────
    private int getWorkingDaysInMonth(Integer month, Integer year) {
        YearMonth yearMonth = YearMonth.of(year, month);
        int workingDays = 0;
        for (int day = 1; day <= yearMonth.lengthOfMonth(); day++) {
            LocalDate date = LocalDate.of(year, month, day);
            DayOfWeek dow = date.getDayOfWeek();
            if (dow != DayOfWeek.SATURDAY && dow != DayOfWeek.SUNDAY) {
                workingDays++;
            }
        }
        return workingDays;
    }

    private PaymentResponse mapToResponse(EngineerPaymentRecord record, Engineer engineer) {
        return PaymentResponse.builder()
                .paymentId(record.getId())
                .engineerId(engineer.getId())
                .engineerName(engineer.getName())
                .month(record.getPaymentMonth())
                .year(record.getPaymentYear())
                .basicSalary(record.getBasicSalary())
                .petrolAllowance(record.getPetrolAllowance())
                .absentDeduction(record.getAbsentDeduction())
                .halfDayDeduction(record.getHalfDayDeduction())
                .lateDayDeduction(record.getLateDayDeduction())
                .advanceDeduction(record.getAdvanceDeduction())
                .welfareDeduction(record.getWelfareDeduction())
                .totalDeduction(record.getTotalDeduction())
                .netPay(record.getNetPay())
                .originalNetPay(record.getOriginalNetPay())
                .isEdited(record.getIsEdited())
                .editRemark(record.getEditRemark())
                .editBy(record.getEditBy())
                .totalWorkingDays(record.getTotalWorkingDays())
                .presentDays(record.getPresentDays())
                .absentDays(record.getAbsentDays())
                .halfDays(record.getHalfDays())
                .lateDays(record.getLateDays())
                .totalKmTravelled(record.getTotalKmTravelled())
                .status(record.getStatus().name())
                .generatedDate(record.getGeneratedDate())
                .paidDate(record.getPaidDate())
                .paidBy(record.getPaidBy())
                .build();
    }

    public List<PaymentResponse> getPaymentsByMonthAndYear(Integer month, Integer year) {
        List<EngineerPaymentRecord> records = paymentRecordRepository
                .findByPaymentMonthAndPaymentYearWithEngineer(month, year);

        return records.stream()
                .map(r-> mapToResponse(r,r.getEngineer()))
                .collect(Collectors.toList());
    }

    @Transactional
    public PaymentResponse editPayment(Long paymentId, EditPaymentRequest request, String editedBy) {

        EngineerPaymentRecord record = paymentRecordRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Payment record not found: " + paymentId));

        // Cannot edit already PAID record
        if (record.getStatus() == EngineerPaymentRecord.PaymentStatus.PAID) {
            throw new BusinessException("Cannot edit a payment that is already PAID.");
        }

        // Save original net pay on first edit only
        if (!record.getIsEdited()) {
            record.setOriginalNetPay(record.getNetPay());
        }

        // ── Validate advance deduction ────────────────────
        if (request.getAdvanceDeduction() != null) {

            // Must be positive
            if (request.getAdvanceDeduction().compareTo(BigDecimal.ZERO) < 0) {
                throw new BusinessException("Advance deduction cannot be negative.");
            }

            // Sum ALL active advances pending amount
            List<EngineerAdvanceRequest> activeAdvances = advanceRepository
                    .findAllByEngineerAndAdvanceStatusIn(
                            record.getEngineer(),
                            List.of(
                                    EngineerAdvanceRequest.AdvanceStatus.APPROVED,
                                    EngineerAdvanceRequest.AdvanceStatus.PARTIALLY_RECOVERED
                            )
                    );

            BigDecimal totalPending = activeAdvances.stream()
                    .map(EngineerAdvanceRequest::getPendingRecoveryAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            if (request.getAdvanceDeduction().compareTo(totalPending) > 0) {
                throw new BusinessException(
                        "Advance deduction (" + request.getAdvanceDeduction() + ") " +
                                "cannot exceed total pending recovery (" + totalPending + ")."
                );
            }


        }

        // ── Validate petrol allowance ─────────────────────
        if (request.getPetrolAllowance() != null
                && request.getPetrolAllowance().compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException("Petrol allowance cannot be negative.");
        }

        // ── Validate late deduction ───────────────────────
        if (request.getLateDayDeduction() != null
                && request.getLateDayDeduction().compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException("Late deduction cannot be negative.");
        }

        // ── Apply changes ─────────────────────────────────
        if (request.getPetrolAllowance()  != null) record.setPetrolAllowance(request.getPetrolAllowance());
        if (request.getLateDayDeduction() != null) record.setLateDayDeduction(request.getLateDayDeduction());
        if (request.getAdvanceDeduction() != null) record.setAdvanceDeduction(request.getAdvanceDeduction());

        // ── Recalculate totals ────────────────────────────
        BigDecimal totalDeduction = record.getAbsentDeduction()
                .add(record.getHalfDayDeduction())
                .add(record.getLateDayDeduction())
                .add(record.getAdvanceDeduction())
                .add(record.getWelfareDeduction());

        BigDecimal netPay = record.getBasicSalary()
                .add(record.getPetrolAllowance())
                .subtract(totalDeduction);

        if (netPay.compareTo(BigDecimal.ZERO) < 0) netPay = BigDecimal.ZERO;

        record.setTotalDeduction(totalDeduction);
        record.setNetPay(netPay);
        record.setIsEdited(true);
        record.setEditRemark(request.getEditRemark());
        record.setEditBy(editedBy);

        EngineerPaymentRecord saved = paymentRecordRepository.save(record);
        log.info("Payment {} edited by {} | oldNetPay={} | newNetPay={}",
                paymentId, editedBy, record.getOriginalNetPay(), netPay);

        return mapToResponse(saved, record.getEngineer());
    }

    @Transactional
    public PaymentResponse markAsPaid(Long paymentId, String paidBy) {

        EngineerPaymentRecord record = paymentRecordRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Payment record not found with id: " + paymentId));

        // Only one check needed
        if (record.getStatus() == EngineerPaymentRecord.PaymentStatus.PAID) {
            throw new DuplicateRecordException("Payment is already marked as PAID.");
        }

        record.setStatus(EngineerPaymentRecord.PaymentStatus.PAID);
        record.setPaidDate(LocalDate.now());
        record.setPaidBy(paidBy);

        // 4. Recover advance automatically
        if (record.getAdvanceDeduction() != null
                && record.getAdvanceDeduction().compareTo(BigDecimal.ZERO) > 0) {
            recoverAdvance(record.getEngineer(), record.getAdvanceDeduction());
        }

        EngineerPaymentRecord saved = paymentRecordRepository.save(record);

        log.info("Payment {} marked as PAID by {} on {}",
                paymentId, paidBy, LocalDate.now());

        return mapToResponse(saved, record.getEngineer());
    }

    private void recoverAdvance(Engineer engineer, BigDecimal recoveredAmount) {

        // Fetch ALL active advances — oldest first
        List<EngineerAdvanceRequest> activeAdvances = advanceRepository
                .findAllByEngineerAndAdvanceStatusInOrderByCreatedAtAsc(
                        engineer,
                        List.of(
                                EngineerAdvanceRequest.AdvanceStatus.APPROVED,
                                EngineerAdvanceRequest.AdvanceStatus.PARTIALLY_RECOVERED
                        )
                );

        if (activeAdvances.isEmpty()) {
            log.info("No active advances for engineer {} — skipping", engineer.getId());
            return;
        }

        // Distribute recovered amount across advances — oldest first
        BigDecimal remaining = recoveredAmount;

        for (EngineerAdvanceRequest advance : activeAdvances) {

            if (remaining.compareTo(BigDecimal.ZERO) <= 0) break;

            BigDecimal pendingBefore = advance.getPendingRecoveryAmount();

            if (remaining.compareTo(pendingBefore) >= 0) {
                // This advance fully recovered
                remaining = remaining.subtract(pendingBefore);
                advance.setPendingRecoveryAmount(BigDecimal.ZERO);
                advance.setAdvanceStatus(EngineerAdvanceRequest.AdvanceStatus.FULLY_RECOVERED);

                log.info("Advance {} FULLY_RECOVERED | amount={}",
                        advance.getId(), pendingBefore);

            } else {
                // This advance partially recovered
                advance.setPendingRecoveryAmount(pendingBefore.subtract(remaining));
                advance.setAdvanceStatus(EngineerAdvanceRequest.AdvanceStatus.PARTIALLY_RECOVERED);

                log.info("Advance {} PARTIALLY_RECOVERED | recoveredNow={} | remaining={}",
                        advance.getId(), remaining, pendingBefore.subtract(remaining));

                remaining = BigDecimal.ZERO;
            }

            advanceRepository.save(advance);
        }
    }



//    // ─────────────────────────────────────────────────────────────────
//    // BULK: Generate monthly payment for ALL active engineers at once
//    // "Active in that month" means:
//    //   - joined on or before last day of month
//    //   - lastWorkingDate is NULL  OR  lastWorkingDate falls within or after month
//    //   - engineerStatus = WORKING  (resigned/terminated are excluded)
//    // ─────────────────────────────────────────────────────────────────
//    public BulkMonthlyPaymentResponse generateBulkMonthlyPayment(LocalDate paymentMonth) {
//
//        LocalDate monthStart = paymentMonth.withDayOfMonth(1);
//        LocalDate monthEnd   = monthStart.plusMonths(1); // exclusive upper bound
//
//        // Fetch only engineers who were active during this month
//        List<Engineer> activeEngineers =
//                engineerRepository.findAllEngineersActiveInMonth(monthStart, monthEnd);
//
//        List<EngineerPaymentResponse> paymentResponses = activeEngineers.stream()
//                .map(eng -> buildOrGetPaymentTransaction(eng, monthStart, monthEnd))
//                .toList();
//
//        // Aggregate totals
//        BigDecimal totalPayable = paymentResponses.stream()
//                .map(EngineerPaymentResponse::getTotalAmountPayable)
//                .reduce(BigDecimal.ZERO, BigDecimal::add);
//
//        BigDecimal totalPaid = paymentResponses.stream()
//                .map(EngineerPaymentResponse::getAmountPaid)
//                .reduce(BigDecimal.ZERO, BigDecimal::add);
//
//        BigDecimal totalPending = paymentResponses.stream()
//                .map(EngineerPaymentResponse::getPendingAmount)
//                .reduce(BigDecimal.ZERO, BigDecimal::add);
//
//        BulkMonthlyPaymentResponse bulk = new BulkMonthlyPaymentResponse();
//        bulk.setPaymentMonth(monthStart);
//        bulk.setTotalEngineers(paymentResponses.size());
//        bulk.setTotalAmountPayable(totalPayable);
//        bulk.setTotalAmountPaid(totalPaid);
//        bulk.setTotalPendingAmount(totalPending);
//        bulk.setEngineerPayments(paymentResponses);
//
//        return bulk;
//    }
//
//    // ─────────────────────────────────────────────────────────────────
//    // SINGLE: Generate payment for one engineer
//    // ─────────────────────────────────────────────────────────────────
//    public EngineerPaymentResponse generateOrGetPayment(Long engineerId, LocalDate paymentMonth) {
//        Engineer engineer = findEngineerOrThrow(engineerId);
//
//        LocalDate monthStart = paymentMonth.withDayOfMonth(1);
//        LocalDate monthEnd   = monthStart.plusMonths(1);
//
//        return buildOrGetPaymentTransaction(engineer, monthStart, monthEnd);
//    }
//
//    // ─────────────────────────────────────────────────────────────────
//    // CORE: builds transaction or returns existing one
//    // ─────────────────────────────────────────────────────────────────
//    private EngineerPaymentResponse buildOrGetPaymentTransaction(
//            Engineer engineer, LocalDate monthStart, LocalDate monthEnd) {
//
//        // Return existing transaction if already generated
//        Optional<EngineerPaymentTransaction> existing =
//                paymentRepository.findByEngineer_IdAndPaymentMonth(
//                        engineer.getId(), monthStart);
//
//        if (existing.isPresent()) {
//            EngineerPaymentTransaction tx = existing.get();
//
////            // ✅ Only freeze when month is truly closed (full payment done)
////            if (tx.getPaymentStatus() == PaymentStatus.PAID) {
////                return toResponse(tx);
////            }
//            return recalculateAndUpdate(tx,engineer,monthStart,monthEnd);
//        }
//
//        // Calculate days worked from attendance
//        List<EngineerAttendance> records =
//                attendanceRepository.findAllByEngineerIdAndMonth(
//                        engineer.getId(), monthStart, monthEnd);
//
//        double daysWorked = records.stream().mapToDouble(r -> {
//            if (r.getAttendanceStatus() == AttendanceStatus.PRESENT)  return 1.0;
//            if (r.getAttendanceStatus() == AttendanceStatus.HALF_DAY) return 0.5;
//            return 0.0;
//        }).sum();
//
//        BigDecimal salaryPerDay  = engineer.getSalaryPerDay();
//        BigDecimal totalPayable  = salaryPerDay
//                .multiply(BigDecimal.valueOf(daysWorked))
//                .setScale(2, RoundingMode.HALF_UP);
//
//        EngineerPaymentTransaction tx = new EngineerPaymentTransaction();
//        tx.setEngineer(engineer);
//        tx.setPaymentMonth(monthStart);
//        tx.setDaysWorked(daysWorked);
//        tx.setSalaryPerDay(salaryPerDay);
//        tx.setTotalAmountPayable(totalPayable);
//        tx.setAmountPaid(BigDecimal.ZERO);
//        tx.setPendingAmount(totalPayable);
//        tx.setPaymentStatus(PaymentStatus.PENDING);
//        tx.setCreatedAt(LocalDateTime.now());
//        tx.setUpdatedAt(LocalDateTime.now());
//
//        return toResponse(paymentRepository.save(tx));
//    }
//
//    // ─────────────────────────────────────────────────────────────────
//    // Record a payment (full or partial)
//    // ─────────────────────────────────────────────────────────────────
//    public EngineerPaymentResponse recordPayment(EngineerPaymentRequest request) {
//        LocalDate monthStart = request.getPaymentMonth().withDayOfMonth(1);
//
//        EngineerPaymentTransaction tx =
//                paymentRepository.findByEngineer_IdAndPaymentMonth(
//                                request.getEngineerId(), monthStart)
//                        .orElseGet(() -> {
//                            // auto-generate if not yet created
//                            generateOrGetPayment(request.getEngineerId(), monthStart);
//                            return paymentRepository
//                                    .findByEngineer_IdAndPaymentMonth(
//                                            request.getEngineerId(), monthStart)
//                                    .orElseThrow(() -> new ResourceNotFoundException(
//                                            "Could not generate payment for engineer: "
//                                                    + request.getEngineerId()));
//                        });
//
//        BigDecimal newAmountPaid = tx.getAmountPaid().add(request.getAmountPaid());
//        BigDecimal pending = tx.getTotalAmountPayable()
//                .subtract(newAmountPaid)
//                .max(BigDecimal.ZERO);
//
//        tx.setAmountPaid(newAmountPaid);
//        tx.setPendingAmount(pending);
//        tx.setRemarks(request.getRemarks());
//        tx.setUpdatedAt(LocalDateTime.now());
//
//        log.info("Pending amount : "+pending);
//
////        // ✅ NEVER set PAID here — month is still open, more attendance can come
////        // PAID is only set via closeMonthPayment() explicitly
////        if (newAmountPaid.compareTo(BigDecimal.ZERO) > 0) {
////            tx.setPaymentStatus(PaymentStatus.PARTIALLY_PAID);
////        }
//
//        if (pending.compareTo(BigDecimal.ZERO) == 0) {
//            tx.setPaymentStatus(PaymentStatus.PAID);
//        } else if (newAmountPaid.compareTo(BigDecimal.ZERO) > 0) {
//            tx.setPaymentStatus(PaymentStatus.PARTIALLY_PAID);
//        }
//
//        return toResponse(paymentRepository.save(tx));
//    }
//
//    public List<EngineerPaymentResponse> getPaymentHistoryByEngineer(Long engineerId) {
//        return paymentRepository.findAllByEngineer_Id(engineerId)
//                .stream().map(this::toResponse).toList();
//    }
//
//    public List<EngineerPaymentResponse> getAllPaymentsByMonth(LocalDate paymentMonth) {
//        return paymentRepository.findAllByPaymentMonth(paymentMonth.withDayOfMonth(1))
//                .stream().map(this::toResponse).toList();
//    }
//
//    public EngineerPaymentResponse getPaymentById(Long paymentId) {
//        return toResponse(paymentRepository.findById(paymentId)
//                .orElseThrow(() -> new ResourceNotFoundException(
//                        "Payment not found with id: " + paymentId)));
//    }
//
//    // ─────────────────────────────────────────────────────────────────
//    // Helper
//    // ─────────────────────────────────────────────────────────────────
//    private Engineer findEngineerOrThrow(Long engineerId) {
//        return engineerRepository.findById(engineerId)
//                .orElseThrow(() -> new ResourceNotFoundException(
//                        "Engineer not found with id: " + engineerId));
//    }
//
//    private EngineerPaymentResponse toResponse(EngineerPaymentTransaction tx) {
//        EngineerPaymentResponse res = new EngineerPaymentResponse();
//        res.setPaymentId(tx.getPaymentId());
//        res.setEngineerId(tx.getEngineer().getId());
//        res.setEngineerName(tx.getEngineer().getName());
//      //  res.setEngineerCode(tx.getEngineer().getEngineerCode());
//      //  res.setDesignation(tx.getEngineer().getDesignation());
//        res.setPaymentMonth(tx.getPaymentMonth());
//        res.setDaysWorked(tx.getDaysWorked());
//        res.setSalaryPerDay(tx.getSalaryPerDay());
//        res.setTotalAmountPayable(tx.getTotalAmountPayable());
//        res.setAmountPaid(tx.getAmountPaid());
//        res.setPendingAmount(tx.getPendingAmount());
//        res.setPaymentStatus(tx.getPaymentStatus());
//        res.setRemarks(tx.getRemarks());
//        res.setCreatedAt(tx.getCreatedAt());
//        res.setUpdatedAt(tx.getUpdatedAt());
//        return res;
//    }
//
////    public EngineerPaymentResponse closeMonthPayment(Long engineerId, LocalDate paymentMonth) {
////        LocalDate monthStart = paymentMonth.withDayOfMonth(1);
////        LocalDate monthEnd   = monthStart.plusMonths(1);
////
////        // ✅ fetch engineer — was missing before
////        Engineer engineer = findEngineerOrThrow(engineerId);
////
////        EngineerPaymentTransaction tx =
////                paymentRepository.findByEngineer_IdAndPaymentMonth(engineerId, monthStart)
////                        .orElseThrow(() -> new ResourceNotFoundException(
////                                "No payment transaction found for engineer: " + engineerId));
////
////        List<EngineerAttendance> records =
////                attendanceRepository.findAllByEngineerIdAndMonth(
////                        engineerId, monthStart, monthEnd);
////
////        double daysWorked = records.stream().mapToDouble(r -> {
////            if (r.getAttendanceStatus() == AttendanceStatus.PRESENT)  return 1.0;
////            if (r.getAttendanceStatus() == AttendanceStatus.HALF_DAY) return 0.5;
////            return 0.0;
////        }).sum();
////
////        BigDecimal totalPayable = engineer.getSalaryPerDay()
////                .multiply(BigDecimal.valueOf(daysWorked))
////                .setScale(2, RoundingMode.HALF_UP);
////
////        BigDecimal pending = totalPayable.subtract(tx.getAmountPaid()).max(BigDecimal.ZERO);
////
////        tx.setDaysWorked(daysWorked);
////        tx.setTotalAmountPayable(totalPayable);
////        tx.setPendingAmount(pending);
////        tx.setPaymentStatus(PaymentStatus.PAID);
////        tx.setUpdatedAt(LocalDateTime.now());
////
////        return toResponse(paymentRepository.save(tx));
////    }
//
//    private EngineerPaymentResponse recalculateAndUpdate(
//            EngineerPaymentTransaction tx,
//            Engineer engineer,
//            LocalDate monthStart,
//            LocalDate monthEnd) {
//
//        List<EngineerAttendance> records =
//                attendanceRepository.findAllByEngineerIdAndMonth(
//                        engineer.getId(), monthStart, monthEnd);
//
//        double daysWorked = records.stream().mapToDouble(r -> {
//            if (r.getAttendanceStatus() == AttendanceStatus.PRESENT)  return 1.0;
//            if (r.getAttendanceStatus() == AttendanceStatus.HALF_DAY) return 0.5;
//            return 0.0;
//        }).sum();
//
//        BigDecimal salaryPerDay  = engineer.getSalaryPerDay();
//        BigDecimal totalPayable  = salaryPerDay
//                .multiply(BigDecimal.valueOf(daysWorked))
//                .setScale(2, RoundingMode.HALF_UP);
//
//        BigDecimal alreadyPaid   = tx.getAmountPaid();
//        BigDecimal pendingAmount = totalPayable.subtract(alreadyPaid)
//                .max(BigDecimal.ZERO);
//
////        // ✅ Status logic: PARTIAL means paid something but month still open
////        PaymentStatus newStatus;
////        if (pendingAmount.compareTo(BigDecimal.ZERO) == 0 && alreadyPaid.compareTo(BigDecimal.ZERO) > 0) {
////            // fully caught up right now — but don't mark PAID here,
////            // PAID should only be set explicitly when employer closes the month
////            newStatus = PaymentStatus.PARTIALLY_PAID;
////        } else if (alreadyPaid.compareTo(BigDecimal.ZERO) > 0) {
////            newStatus = PaymentStatus.PARTIALLY_PAID; // mid-month advance, more attendance coming
////        } else {
////            newStatus = PaymentStatus.PENDING;
////        }
//
//        // ✅ Status logic: PARTIAL means paid something but month still open
//        PaymentStatus newStatus;
//        if (pendingAmount.compareTo(BigDecimal.ZERO) == 0) {
//            // fully caught up right now — but don't mark PAID here,
//            // PAID should only be set explicitly when employer closes the month
//            newStatus = PaymentStatus.PAID;
//        } else if (alreadyPaid.compareTo(BigDecimal.ZERO) > 0) {
//            newStatus = PaymentStatus.PARTIALLY_PAID; // mid-month advance, more attendance coming
//        } else {
//            newStatus = PaymentStatus.PENDING;
//        }
//
//        tx.setDaysWorked(daysWorked);
//        tx.setTotalAmountPayable(totalPayable);
//        tx.setPendingAmount(pendingAmount);
//        tx.setPaymentStatus(newStatus);
//        tx.setUpdatedAt(LocalDateTime.now());
//
//        return toResponse(paymentRepository.save(tx));
//    }
}