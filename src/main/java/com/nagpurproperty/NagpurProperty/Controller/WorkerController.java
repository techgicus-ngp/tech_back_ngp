package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.WorkerDto.AttendanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.WorkerDto.WorkerAttendanceResponseDTO;
import com.nagpurproperty.NagpurProperty.Entity.Worker;
import com.nagpurproperty.NagpurProperty.Entity.WorkerAttendance;
import com.nagpurproperty.NagpurProperty.Entity.WorkerPayment;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceType;
import com.nagpurproperty.NagpurProperty.Repository.WorkerRepository;
import com.nagpurproperty.NagpurProperty.Service.WorkerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workers")
@PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer','SuperEngineer')")
public class WorkerController {

    @Autowired
    private WorkerService workerService;



    @PostMapping("/add")
    public ResponseEntity<Worker> addWorker(@RequestBody Worker worker) {
        return ResponseEntity.ok(workerService.addWorker(worker));
    }

    @PostMapping("/{workerId}/addPayment")
    public ResponseEntity<WorkerPayment> addPayment(
            @PathVariable Long workerId,
            @RequestParam Double amountPaid,
            @RequestParam(required = false) String remark) {
        return ResponseEntity.ok(workerService.addPayment(workerId, amountPaid, remark));
    }

//    @PostMapping("/{workerId}/attendance")
//    public ResponseEntity<WorkerAttendance> markAttendance(
//            @PathVariable Long workerId,
//            @RequestParam boolean present) {
//        return ResponseEntity.ok(workerService.markAttendance(workerId, present));
//    }

//    @GetMapping("/{workerId}/attendance")
//    public ResponseEntity<WorkerAttendance> markAttendance(
//            @PathVariable Long workerId,
//            @RequestParam AttendanceType attendanceType) {
//
//        return ResponseEntity.ok(
//                workerService.markAttendance(workerId, attendanceType)
//        );
//    }

    @GetMapping("/{workerId}/attendance")
    public ResponseEntity<List<WorkerAttendance>> getWorkerAttendance(
            @PathVariable Long workerId) {

        return ResponseEntity.ok(
                workerService.getWorkerAttendance(workerId)
        );
    }


    @PostMapping("/attendance/bulk")
    public ResponseEntity<List<WorkerAttendance>> markBulkAttendance(@RequestBody List<AttendanceRequest> attendanceRequests) {
        List<WorkerAttendance> attendances = workerService.markBulkAttendance(attendanceRequests);
        return ResponseEntity.ok(attendances);
    }


    @GetMapping("/{workerId}/payments")
    public ResponseEntity<List<WorkerPayment>> getPaymentHistory(@PathVariable Long workerId) {
        return ResponseEntity.ok(workerService.getPaymentHistory(workerId));
    }

    @GetMapping("/{workerId}/attendanceHistory")
    public ResponseEntity<List<WorkerAttendanceResponseDTO>> getAttendanceHistory(@PathVariable Long workerId) {
        return ResponseEntity.ok(workerService.getAttendanceHistory(workerId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Worker> getWorkerById(@PathVariable Long id) {
        return ResponseEntity.ok(workerService.getWorkerById(id));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteWorker(@PathVariable Long id){
        return ResponseEntity.ok(workerService.deleteWorker(id));

    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Worker> updateWorker(@PathVariable Long id, @RequestBody Worker updatedWorker) {
        return ResponseEntity.ok(workerService.updateWorker(id, updatedWorker));
    }


    @GetMapping("/all")
    public ResponseEntity<List<Worker>> getAllWorkers() {
        return ResponseEntity.ok(workerService.getAllWorkers());
    }
}
