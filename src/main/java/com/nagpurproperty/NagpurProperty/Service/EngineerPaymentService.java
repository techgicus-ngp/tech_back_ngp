package com.nagpurproperty.NagpurProperty.Service;




import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.request.EngineerPaymentRequest;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.BulkMonthlyPaymentResponse;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerPaymentResponse;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendance;
import com.nagpurproperty.NagpurProperty.Entity.EngineerPaymentTransaction;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PaymentStatus;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.EngineerAttendanceRepository;
import com.nagpurproperty.NagpurProperty.Repository.EngineerPaymentTransactionRepository;
import com.nagpurproperty.NagpurProperty.Repository.EngineerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EngineerPaymentService {

    private final EngineerRepository engineerRepository;
    private final EngineerAttendanceRepository attendanceRepository;
    private final EngineerPaymentTransactionRepository paymentRepository;

    @Autowired
    public EngineerPaymentService(EngineerRepository engineerRepository,
                                  EngineerAttendanceRepository attendanceRepository,
                                  EngineerPaymentTransactionRepository paymentRepository) {
        this.engineerRepository = engineerRepository;
        this.attendanceRepository = attendanceRepository;
        this.paymentRepository = paymentRepository;
    }

    // ─────────────────────────────────────────────────────────────────
    // BULK: Generate monthly payment for ALL active engineers at once
    // "Active in that month" means:
    //   - joined on or before last day of month
    //   - lastWorkingDate is NULL  OR  lastWorkingDate falls within or after month
    //   - engineerStatus = WORKING  (resigned/terminated are excluded)
    // ─────────────────────────────────────────────────────────────────
    public BulkMonthlyPaymentResponse generateBulkMonthlyPayment(LocalDate paymentMonth) {

        LocalDate monthStart = paymentMonth.withDayOfMonth(1);
        LocalDate monthEnd   = monthStart.plusMonths(1); // exclusive upper bound

        // Fetch only engineers who were active during this month
        List<Engineer> activeEngineers =
                engineerRepository.findAllEngineersActiveInMonth(monthStart, monthEnd);

        List<EngineerPaymentResponse> paymentResponses = activeEngineers.stream()
                .map(eng -> buildOrGetPaymentTransaction(eng, monthStart, monthEnd))
                .toList();

        // Aggregate totals
        BigDecimal totalPayable = paymentResponses.stream()
                .map(EngineerPaymentResponse::getTotalAmountPayable)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalPaid = paymentResponses.stream()
                .map(EngineerPaymentResponse::getAmountPaid)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalPending = paymentResponses.stream()
                .map(EngineerPaymentResponse::getPendingAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BulkMonthlyPaymentResponse bulk = new BulkMonthlyPaymentResponse();
        bulk.setPaymentMonth(monthStart);
        bulk.setTotalEngineers(paymentResponses.size());
        bulk.setTotalAmountPayable(totalPayable);
        bulk.setTotalAmountPaid(totalPaid);
        bulk.setTotalPendingAmount(totalPending);
        bulk.setEngineerPayments(paymentResponses);

        return bulk;
    }

    // ─────────────────────────────────────────────────────────────────
    // SINGLE: Generate payment for one engineer
    // ─────────────────────────────────────────────────────────────────
    public EngineerPaymentResponse generateOrGetPayment(Long engineerId, LocalDate paymentMonth) {
        Engineer engineer = findEngineerOrThrow(engineerId);

        LocalDate monthStart = paymentMonth.withDayOfMonth(1);
        LocalDate monthEnd   = monthStart.plusMonths(1);

        return buildOrGetPaymentTransaction(engineer, monthStart, monthEnd);
    }

    // ─────────────────────────────────────────────────────────────────
    // CORE: builds transaction or returns existing one
    // ─────────────────────────────────────────────────────────────────
    private EngineerPaymentResponse buildOrGetPaymentTransaction(
            Engineer engineer, LocalDate monthStart, LocalDate monthEnd) {

        // Return existing transaction if already generated
        Optional<EngineerPaymentTransaction> existing =
                paymentRepository.findByEngineer_IdAndPaymentMonth(
                        engineer.getId(), monthStart);

        if (existing.isPresent()) {
            return toResponse(existing.get());
        }

        // Calculate days worked from attendance
        List<EngineerAttendance> records =
                attendanceRepository.findAllByEngineerIdAndMonth(
                        engineer.getId(), monthStart, monthEnd);

        double daysWorked = records.stream().mapToDouble(r -> {
            if (r.getAttendanceStatus() == AttendanceStatus.PRESENT)  return 1.0;
            if (r.getAttendanceStatus() == AttendanceStatus.HALF_DAY) return 0.5;
            return 0.0;
        }).sum();

        BigDecimal salaryPerDay  = engineer.getSalaryPerDay();
        BigDecimal totalPayable  = salaryPerDay
                .multiply(BigDecimal.valueOf(daysWorked))
                .setScale(2, RoundingMode.HALF_UP);

        EngineerPaymentTransaction tx = new EngineerPaymentTransaction();
        tx.setEngineer(engineer);
        tx.setPaymentMonth(monthStart);
        tx.setDaysWorked(daysWorked);
        tx.setSalaryPerDay(salaryPerDay);
        tx.setTotalAmountPayable(totalPayable);
        tx.setAmountPaid(BigDecimal.ZERO);
        tx.setPendingAmount(totalPayable);
        tx.setPaymentStatus(PaymentStatus.PENDING);
        tx.setCreatedAt(LocalDateTime.now());
        tx.setUpdatedAt(LocalDateTime.now());

        return toResponse(paymentRepository.save(tx));
    }

    // ─────────────────────────────────────────────────────────────────
    // Record a payment (full or partial)
    // ─────────────────────────────────────────────────────────────────
    public EngineerPaymentResponse recordPayment(EngineerPaymentRequest request) {
        LocalDate monthStart = request.getPaymentMonth().withDayOfMonth(1);

        EngineerPaymentTransaction tx =
                paymentRepository.findByEngineer_IdAndPaymentMonth(
                                request.getEngineerId(), monthStart)
                        .orElseGet(() -> {
                            // auto-generate if not yet created
                            generateOrGetPayment(request.getEngineerId(), monthStart);
                            return paymentRepository
                                    .findByEngineer_IdAndPaymentMonth(
                                            request.getEngineerId(), monthStart)
                                    .orElseThrow(() -> new ResourceNotFoundException(
                                            "Could not generate payment for engineer: "
                                                    + request.getEngineerId()));
                        });

        BigDecimal newAmountPaid = tx.getAmountPaid().add(request.getAmountPaid());
        BigDecimal pending = tx.getTotalAmountPayable()
                .subtract(newAmountPaid)
                .max(BigDecimal.ZERO);

        tx.setAmountPaid(newAmountPaid);
        tx.setPendingAmount(pending);
        tx.setRemarks(request.getRemarks());
        tx.setUpdatedAt(LocalDateTime.now());

        if (pending.compareTo(BigDecimal.ZERO) == 0) {
            tx.setPaymentStatus(PaymentStatus.PAID);
        } else if (newAmountPaid.compareTo(BigDecimal.ZERO) > 0) {
            tx.setPaymentStatus(PaymentStatus.PARTIALLY_PAID);
        }

        return toResponse(paymentRepository.save(tx));
    }

    public List<EngineerPaymentResponse> getPaymentHistoryByEngineer(Long engineerId) {
        return paymentRepository.findAllByEngineer_Id(engineerId)
                .stream().map(this::toResponse).toList();
    }

    public List<EngineerPaymentResponse> getAllPaymentsByMonth(LocalDate paymentMonth) {
        return paymentRepository.findAllByPaymentMonth(paymentMonth.withDayOfMonth(1))
                .stream().map(this::toResponse).toList();
    }

    public EngineerPaymentResponse getPaymentById(Long paymentId) {
        return toResponse(paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Payment not found with id: " + paymentId)));
    }

    // ─────────────────────────────────────────────────────────────────
    // Helper
    // ─────────────────────────────────────────────────────────────────
    private Engineer findEngineerOrThrow(Long engineerId) {
        return engineerRepository.findById(engineerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Engineer not found with id: " + engineerId));
    }

    private EngineerPaymentResponse toResponse(EngineerPaymentTransaction tx) {
        EngineerPaymentResponse res = new EngineerPaymentResponse();
        res.setPaymentId(tx.getPaymentId());
        res.setEngineerId(tx.getEngineer().getId());
        res.setEngineerName(tx.getEngineer().getName());
      //  res.setEngineerCode(tx.getEngineer().getEngineerCode());
      //  res.setDesignation(tx.getEngineer().getDesignation());
        res.setPaymentMonth(tx.getPaymentMonth());
        res.setDaysWorked(tx.getDaysWorked());
        res.setSalaryPerDay(tx.getSalaryPerDay());
        res.setTotalAmountPayable(tx.getTotalAmountPayable());
        res.setAmountPaid(tx.getAmountPaid());
        res.setPendingAmount(tx.getPendingAmount());
        res.setPaymentStatus(tx.getPaymentStatus());
        res.setRemarks(tx.getRemarks());
        res.setCreatedAt(tx.getCreatedAt());
        res.setUpdatedAt(tx.getUpdatedAt());
        return res;
    }
}