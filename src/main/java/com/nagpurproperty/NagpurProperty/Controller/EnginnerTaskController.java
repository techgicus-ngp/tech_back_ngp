package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.EngineerTask.CreateTaskRequest;
import com.nagpurproperty.NagpurProperty.DTO.EngineerTask.TaskResponseDTO;
import com.nagpurproperty.NagpurProperty.DTO.EngineerTask.TaskStatusUpdateDTO;
import com.nagpurproperty.NagpurProperty.Entity.EnginnerTask;
import com.nagpurproperty.NagpurProperty.Service.EnginnerTaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Engineer")
@RequiredArgsConstructor
public class EnginnerTaskController {

    private final EnginnerTaskService taskService;


    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer','SuperEngineer')")
    public ResponseEntity<EnginnerTask> createTask(
            @Valid @RequestBody CreateTaskRequest request) {

        EnginnerTask task = taskService.createTask(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }


    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer','SuperEngineer')")
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks() {

        List<TaskResponseDTO> tasks = taskService.getAllTasks();

        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/my-tasks/{engineerId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer','SuperEngineer')")
    public ResponseEntity<List<TaskResponseDTO>> getMyTasks(
            @PathVariable Long engineerId) {

        return ResponseEntity.ok(
                taskService.getMyTasks(engineerId)
        );
    }


    @PutMapping("/my-tasks/{taskId}/{engineerId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer','SuperEngineer')")
    public ResponseEntity<TaskResponseDTO> updateMyTask(
            @PathVariable Long taskId,
            @PathVariable Long engineerId,
            @RequestBody EnginnerTask updatedTask) {

        return ResponseEntity.ok(
                taskService.updateMyTask(taskId, engineerId, updatedTask)
        );
    }

    @DeleteMapping("/my-tasks/{taskId}/{engineerId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer','SuperEngineer')")
    public ResponseEntity<String> deleteMyTask(
            @PathVariable Long taskId,
            @PathVariable Long engineerId) {

        taskService.deleteMyTask(taskId, engineerId);

        return ResponseEntity.ok("Task and task history deleted successfully");
    }





    @PatchMapping("/my-tasks/{taskId}/{engineerId}/status")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer','SuperEngineer')")
    public ResponseEntity<TaskResponseDTO> updateTaskStatus(
            @PathVariable Long taskId,
            @PathVariable Long engineerId,
            @RequestBody TaskStatusUpdateDTO dto) {

        return ResponseEntity.ok(
                taskService.updateTaskStatus(taskId, engineerId, dto)
        );
    }
}
