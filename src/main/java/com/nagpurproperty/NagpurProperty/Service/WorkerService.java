package com.nagpurproperty.NagpurProperty.Service;

import com.google.api.client.util.store.AbstractMemoryDataStore;
import com.nagpurproperty.NagpurProperty.DTO.WorkerDto.AttendanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.WorkerDto.WorkerAttendanceResponseDTO;
import com.nagpurproperty.NagpurProperty.Entity.Worker;
import com.nagpurproperty.NagpurProperty.Entity.WorkerAttendance;
import com.nagpurproperty.NagpurProperty.Entity.WorkerPayment;
import com.nagpurproperty.NagpurProperty.Repository.WorkerAttendanceRepository;
import com.nagpurproperty.NagpurProperty.Repository.WorkerPaymentRepository;
import com.nagpurproperty.NagpurProperty.Repository.WorkerRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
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
    public WorkerPayment addPayment(Long workerId, Double amountPaid, String remark) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        WorkerPayment payment = new WorkerPayment();
        payment.setWorker(worker);
        payment.setAmountPaid(amountPaid);
        payment.setRemark(remark);
        paymentRepository.save(payment);

        worker.setPaidAmount(worker.getPaidAmount() + amountPaid);
        worker.setBalanceAmount(worker.getTotalAmount() - worker.getPaidAmount());
        workerRepository.save(worker);

        return payment;
    }

    // Mark daily attendance
    public WorkerAttendance markAttendance(Long workerId, boolean present) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        WorkerAttendance attendance = new WorkerAttendance();
        attendance.setWorker(worker);
        attendance.setPresent(present);
        attendanceRepository.save(attendance);

        if (present) {
            worker.setDaysWorked(worker.getDaysWorked() + 1);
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
                i.getPresent(),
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

    public List<WorkerAttendance> markBulkAttendance(List<AttendanceRequest> attendanceRequests) {
        List<WorkerAttendance> attendanceList = new ArrayList<>();

        for (AttendanceRequest request : attendanceRequests) {
            Worker worker = workerRepository.findById(request.getWorkerId())
                    .orElseThrow(() -> new RuntimeException("Worker not found: " + request.getWorkerId()));

            WorkerAttendance attendance = new WorkerAttendance();
            attendance.setWorker(worker);
            attendance.setPresent(request.isPresent());
            attendance.setDate(request.getDate());
            attendanceRepository.save(attendance);

            if (request.isPresent()) {
                worker.setDaysWorked(worker.getDaysWorked() + 1);
                worker.setTotalAmount(worker.getDaysWorked() * worker.getDailyWage());
                worker.setBalanceAmount(worker.getTotalAmount() - worker.getPaidAmount());
                workerRepository.save(worker);
            }

            attendanceList.add(attendance);
        }

        return attendanceList;
    }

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

}
