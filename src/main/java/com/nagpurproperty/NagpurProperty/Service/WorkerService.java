package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.WorkerDto.*;
import com.nagpurproperty.NagpurProperty.Entity.Worker;
import com.nagpurproperty.NagpurProperty.Entity.WorkerAttendance;
import com.nagpurproperty.NagpurProperty.Entity.WorkerPayment;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceType;
import com.nagpurproperty.NagpurProperty.Repository.WorkerAttendanceRepository;
import com.nagpurproperty.NagpurProperty.Repository.WorkerPaymentRepository;
import com.nagpurproperty.NagpurProperty.Repository.WorkerRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class WorkerService {

    @Autowired
    private WorkerRepository workerRepository;

    @Autowired
    private WorkerPaymentRepository paymentRepository;

    @Autowired
    private WorkerAttendanceRepository attendanceRepository;

    // Add payment to a particular worker
    public WorkerPayment addPayment(Long workerId, Double amountPaid, String remark,String siteName) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        WorkerPayment payment = new WorkerPayment();
        payment.setWorker(worker);
        payment.setAmountPaid(amountPaid);
        payment.setRemark(remark);
        payment.setSiteName(siteName);
        paymentRepository.save(payment);

        worker.setPaidAmount(worker.getPaidAmount() + amountPaid);
        worker.setBalanceAmount(worker.getTotalAmount() - worker.getPaidAmount());
        workerRepository.save(worker);

        return payment;
    }

//    // Mark daily attendance
//    public WorkerAttendance markAttendance(Long workerId, boolean present) {
//        Worker worker = workerRepository.findById(workerId)
//                .orElseThrow(() -> new RuntimeException("Worker not found"));
//
//        WorkerAttendance attendance = new WorkerAttendance();
//        attendance.setWorker(worker);
//      //  attendance.setPresent(present);
//        attendanceRepository.save(attendance);
//
//        if (present) {
//            worker.setDaysWorked(worker.getDaysWorked() + 1);
//            worker.setTotalAmount(worker.getDaysWorked() * worker.getDailyWage());
//            worker.setBalanceAmount(worker.getTotalAmount() - worker.getPaidAmount());
//            workerRepository.save(worker);
//        }
//
//        return attendance;
//    }

    public WorkerAttendance markAttendance(Long workerId, AttendanceType attendanceType) {

        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        WorkerAttendance attendance = new WorkerAttendance();
        attendance.setWorker(worker);
        attendance.setDate(LocalDate.now());
        attendance.setAttendanceType(attendanceType);

        attendanceRepository.save(attendance);

        double dayFactor = getDayFactor(attendanceType);

        if (dayFactor > 0) {
            worker.setDaysWorked( (worker.getDaysWorked() + dayFactor));
            worker.setTotalAmount(worker.getDaysWorked() * worker.getDailyWage());
            worker.setBalanceAmount(worker.getTotalAmount() - worker.getPaidAmount());
            workerRepository.save(worker);
        }

        return attendance;
    }


    public List<WorkerPayment> getPaymentHistory(Long workerId) {
        return paymentRepository.findByWorkerId(workerId);
    }

    public List<WorkerAttendanceResponseDTO> getAttendanceHistory(Long workerId) {
        List<WorkerAttendance> workerAttendances= attendanceRepository.findByWorkerId(workerId);
        return workerAttendances.stream().map( i-> new WorkerAttendanceResponseDTO(
                i.getId(),
                i.getDate(),
                i.getAttendanceType(),
                i.getWorker().getWorkerName(),
                i.getWorker().getDaysWorked(),
                i.getWorker().getSiteName()
        )).collect(Collectors.toList());

    }

    public Worker getWorkerById(Long id) {
        return workerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Worker not found"));
    }

    public List<Worker> getAllWorkers() {
        return workerRepository.findAll();
    }



    public Worker addWorker(Worker worker) {
        return workerRepository.save(worker);
    }

    public List<WorkerAttendance> markBulkAttendance(List<AttendanceRequest> requests) {

        List<WorkerAttendance> attendanceList = new ArrayList<>();

        for (AttendanceRequest request : requests) {

            Worker worker = workerRepository.findById(request.getWorkerId())
                    .orElseThrow(() -> new RuntimeException("Worker not found"));

            WorkerAttendance attendance = new WorkerAttendance();
            attendance.setWorker(worker);
            attendance.setDate(request.getDate());
            attendance.setAttendanceType(request.getAttendanceType());
            attendance.setSiteName(request.getSiteName());
            attendanceRepository.save(attendance);

            Double dayFactor = getDayFactor(request.getAttendanceType());

            if (dayFactor > 0) {
                worker.setDaysWorked( (worker.getDaysWorked() + dayFactor));
                worker.setTotalAmount(worker.getDaysWorked() * worker.getDailyWage());
                worker.setBalanceAmount(worker.getTotalAmount() - worker.getPaidAmount());
                workerRepository.save(worker);
            }

            attendanceList.add(attendance);
        }

        return attendanceList;
    }

    private double getDayFactor(AttendanceType type) {
        return switch (type) {
            case FULL_DAY, NIGHT_SHIFT -> 1.0;
            case HALF_DAY -> 0.5;
            case SECOND_SHIFT -> 0.75;
            default -> 0.0;
        };
    }


//    public List<WorkerAttendance> markBulkAttendance(List<AttendanceRequest> attendanceRequests) {
//        List<WorkerAttendance> attendanceList = new ArrayList<>();
//
//        for (AttendanceRequest request : attendanceRequests) {
//            Worker worker = workerRepository.findById(request.getWorkerId())
//                    .orElseThrow(() -> new RuntimeException("Worker not found: " + request.getWorkerId()));
//
//            WorkerAttendance attendance = new WorkerAttendance();
//            attendance.setWorker(worker);
//            attendance.setPresent(request.isPresent());
//            attendance.setDate(request.getDate());
//            attendanceRepository.save(attendance);
//
//            if (request.isPresent()) {
//                worker.setDaysWorked(worker.getDaysWorked() + 1);
//                worker.setTotalAmount(worker.getDaysWorked() * worker.getDailyWage());
//                worker.setBalanceAmount(worker.getTotalAmount() - worker.getPaidAmount());
//                workerRepository.save(worker);
//            }
//
//            attendanceList.add(attendance);
//        }
//
//        return attendanceList;
//    }

    public String deleteWorker(Long id) {
        workerRepository.deleteById(id);
        return "worker delete Succesfully";
    }

    public Worker updateWorker(Long id, Worker updatedWorker) {
        Worker existing = workerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Worker not found with ID: " + id));

        existing.setWorkerName(updatedWorker.getWorkerName());
        existing.setDailyWage(updatedWorker.getDailyWage());
        existing.setGender(updatedWorker.getGender());
        existing.setWorkerType(updatedWorker.getWorkerType());
        existing.setSiteName(updatedWorker.getSiteName());
        existing.setEngineerName(updatedWorker.getEngineerName());

        // Optional fields (only update if provided)
        if (updatedWorker.getTotalAmount() != null) {
            existing.setTotalAmount(updatedWorker.getTotalAmount());
        }
        if (updatedWorker.getPaidAmount() != null) {
            existing.setPaidAmount(updatedWorker.getPaidAmount());
        }
        if (updatedWorker.getBalanceAmount() != null) {
            existing.setBalanceAmount(updatedWorker.getBalanceAmount());
        }
        if (updatedWorker.getDaysWorked() != null) {
            existing.setDaysWorked(updatedWorker.getDaysWorked());
        }

        return workerRepository.save(existing);
    }

    public List<WorkerAttendance> getWorkerAttendance(Long workerId) {

        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        return attendanceRepository.findByWorker(worker);
    }

    public WorkerReportDTO getWorkerReport(Long workerId) {

        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        List<WorkerAttendance> attendanceList =
                attendanceRepository.findByWorkerId(workerId);

        List<WorkerPayment> paymentList =
                paymentRepository.findByWorkerId(workerId);

        double daysWorked = 0;
        List<AttendanceDTO> attendanceDTOList = new ArrayList<>();

        for (WorkerAttendance att : attendanceList) {

            AttendanceDTO dto = new AttendanceDTO();
            dto.setDate(att.getDate());
            dto.setAttendanceType(att.getAttendanceType());

            attendanceDTOList.add(dto);

            if (att.getAttendanceType() == AttendanceType.FULL_DAY ||
                    att.getAttendanceType() == AttendanceType.HALF_DAY ||
                    att.getAttendanceType() == AttendanceType.NIGHT_SHIFT) {
                daysWorked++;
            }
        }

        double totalWage = daysWorked * worker.getDailyWage();

        double totalPaid = 0;
        List<PaymentDTO> paymentDTOList = new ArrayList<>();

        for (WorkerPayment pay : paymentList) {

            PaymentDTO dto = new PaymentDTO();
            dto.setPaymentDate(pay.getPaymentDate());
            dto.setAmountPaid(pay.getAmountPaid());
            dto.setRemark(pay.getRemark());

            paymentDTOList.add(dto);

            totalPaid += pay.getAmountPaid();
        }

        double balance = totalWage - totalPaid;

        WorkerReportDTO report = new WorkerReportDTO();
        report.setWorkerId(worker.getId());
        report.setWorkerName(worker.getWorkerName());
        report.setSiteName(worker.getSiteName());

        report.setTotalDaysWorked(daysWorked);
        report.setTotalWageAmount(totalWage);

        report.setTotalPaidAmount(totalPaid);
        report.setBalanceAmount(balance);

        report.setAttendance(attendanceDTOList);
        report.setPayments(paymentDTOList);

        return report;
    }

    public SiteReportDTO getSiteReport(String siteName, LocalDate start, LocalDate end) {

        List<Worker> workers = workerRepository.findBySiteName(siteName);

        List<WorkerSummaryDTO> summaryList = new ArrayList<>();

        for (Worker worker : workers) {

            List<WorkerAttendance> attendanceList =
                    attendanceRepository
                            .findByWorkerIdAndDateBetween(worker.getId(), start, end);

            List<WorkerPayment> paymentList =
                    paymentRepository
                            .findByWorkerIdAndPaymentDateBetween(worker.getId(), start, end);

            double daysWorked = 0;

            for (WorkerAttendance att : attendanceList) {
                if (att.getAttendanceType() == AttendanceType.FULL_DAY ||
                        att.getAttendanceType() == AttendanceType.HALF_DAY ||
                        att.getAttendanceType() == AttendanceType.NIGHT_SHIFT) {
                    daysWorked++;
                }
            }

            double totalSalary = daysWorked * worker.getDailyWage();

            double totalPaid = 0;
            for (WorkerPayment pay : paymentList) {
                totalPaid += pay.getAmountPaid();
            }

            double balance = totalSalary - totalPaid;

            WorkerSummaryDTO dto = new WorkerSummaryDTO();
            dto.setWorkerName(worker.getWorkerName());
            dto.setDaysWorked(daysWorked);
            dto.setTotalSalary(totalSalary);
            dto.setTotalPaid(totalPaid);
            dto.setBalance(balance);

            summaryList.add(dto);
        }

        SiteReportDTO report = new SiteReportDTO();
        report.setSiteName(siteName);
        report.setWorkers(summaryList);

        return report;
    }







    public List<WorkerSiteDetailsDTO> getSiteWiseDetails(Long workerId) {

        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() ->
                        new RuntimeException("Worker not found"));

        List<WorkerAttendance> attendanceList =
                attendanceRepository.findByWorkerId(workerId);

        List<WorkerPayment> paymentList =
                paymentRepository.findByWorkerId(workerId);

        // Get all sites from attendance and payment history
        Set<String> sites = new HashSet<>();

        attendanceList.stream()
                .map(WorkerAttendance::getSiteName)
                .filter(Objects::nonNull)
                .forEach(sites::add);

        paymentList.stream()
                .map(WorkerPayment::getSiteName)
                .filter(Objects::nonNull)
                .forEach(sites::add);

        List<WorkerSiteDetailsDTO> result = new ArrayList<>();

        for (String site : sites) {

            // Site-wise attendance
            List<WorkerAttendance> siteAttendance =
                    attendanceList.stream()
                            .filter(a -> site.equals(a.getSiteName()))
                            .sorted(Comparator.comparing(
                                    WorkerAttendance::getDate))
                            .toList();

            // Site-wise payments
            List<WorkerPayment> sitePayments =
                    paymentList.stream()
                            .filter(p -> site.equals(p.getSiteName()))
                            .sorted(Comparator.comparing(
                                    WorkerPayment::getPaymentDate))
                            .toList();

            // Calculate working days
            double daysWorked = siteAttendance.stream()
                    .mapToDouble(a -> getDayFactor(
                            a.getAttendanceType()))
                    .sum();

            // Calculate total earned amount
            double totalAmount =
                    daysWorked * worker.getDailyWage();

            // Calculate total paid amount
            double totalPaid = sitePayments.stream()
                    .mapToDouble(p -> p.getAmountPaid() == null
                            ? 0.0 : p.getAmountPaid())
                    .sum();

            // Calculate remaining balance
            double remainingAmount = totalAmount - totalPaid;

            // Convert payment history to DTO
            List<WorkerPaymentHistoryDTO> paymentHistory =
                    sitePayments.stream()
                            .map(p -> new WorkerPaymentHistoryDTO(
                                    p.getId(),
                                    p.getAmountPaid(),
                                    p.getPaymentDate(),
                                    p.getRemark()
                            ))
                            .toList();

            // Convert attendance history to DTO
            List<WorkerAttendanceHistoryDTO> attendanceHistory =
                    siteAttendance.stream()
                            .map(a -> {

                                double factor =
                                        getDayFactor(a.getAttendanceType());

                                double earnedAmount =
                                        factor * worker.getDailyWage();

                                return new WorkerAttendanceHistoryDTO(
                                        a.getId(),
                                        a.getDate(),
                                        a.getAttendanceType(),
                                        factor,
                                        earnedAmount
                                );
                            })
                            .toList();

            // Create site-wise response
            WorkerSiteDetailsDTO dto =
                    new WorkerSiteDetailsDTO(
                            worker.getId(),
                            worker.getWorkerName(),
                            site,
                            worker.getDailyWage(),
                            daysWorked,
                            totalAmount,
                            totalPaid,
                            remainingAmount,
                            paymentHistory,
                            attendanceHistory
                    );

            result.add(dto);
        }

        return result;
    }


    // Attendance calculation


}
