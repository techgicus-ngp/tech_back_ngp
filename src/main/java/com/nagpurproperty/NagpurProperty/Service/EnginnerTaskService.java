package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.EngineerTask.CreateTaskRequest;
import com.nagpurproperty.NagpurProperty.DTO.EngineerTask.TaskResponseDTO;
import com.nagpurproperty.NagpurProperty.DTO.EngineerTask.TaskStatusUpdateDTO;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.EnginnerTask;
import com.nagpurproperty.NagpurProperty.Entity.SuperEnginner;
import com.nagpurproperty.NagpurProperty.Entity.TaskHistory;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskPriority;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;
import com.nagpurproperty.NagpurProperty.Repository.EngineerRepository;
import com.nagpurproperty.NagpurProperty.Repository.EnginnerTaskRepository;
import com.nagpurproperty.NagpurProperty.Repository.SuperEnginnerRepository;
import com.nagpurproperty.NagpurProperty.Repository.TaskHistoryRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnginnerTaskService {


    private final EnginnerTaskRepository taskRepository;
    private final SuperEnginnerRepository superEnginnerRepository;
    private final EngineerRepository engineerRepository;
    private final TaskHistoryRepository taskHistoryRepository;


    @Transactional
    public EnginnerTask createTask(CreateTaskRequest request) {

        SuperEnginner superEnginner =
                superEnginnerRepository.findByName(request.getAssignedByName())
                        .orElseThrow(() ->
                                new RuntimeException("Super Engineer not found"));

        Engineer engineer =
                engineerRepository.findByName(request.getAssignedToName())
                        .orElseThrow(() ->
                                new RuntimeException("Engineer not found"));

        // Create task
        EnginnerTask task = EnginnerTask.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .priority(request.getPriority() == null
                        ? TaskPriority.MEDIUM
                        : request.getPriority())
                .status(TaskStatus.ASSIGNED)
                .dueDate(request.getDueDate())
                .assignedBy(superEnginner)
                .assignedTo(engineer)
                .build();

        // Save task
        EnginnerTask savedTask = taskRepository.save(task);

        // Create initial history
        TaskHistory history = TaskHistory.builder()
                .task(savedTask)
                .previousStatus(null)
                .newStatus(TaskStatus.ASSIGNED)
                .action("TASK_ASSIGNED")
                .reason("Task created and assigned by Super Engineer")
                .changedBy("SUPER_ENGINEER_ID:" + superEnginner.getId())
                .build();

        taskHistoryRepository.save(history);

        return savedTask;
    }

    public List<TaskResponseDTO> getAllTasks() {

        List<TaskResponseDTO> list = new ArrayList<>();

        List<EnginnerTask> tasks = taskRepository.findAll();

        for (EnginnerTask enginnerTask : tasks) {

            String reason = null;

            List<TaskHistory> histories =
                    taskHistoryRepository
                            .findByTask_IdAndActionOrderByChangedAtDesc(
                                    enginnerTask.getId(),
                                    "TASK_DELAYED"
                            );

            if (histories != null && !histories.isEmpty()) {
                reason = histories.get(0).getReason();
            }

            TaskResponseDTO taskResponse =
                    TaskResponseDTO.fromEntity(enginnerTask, reason);

            list.add(taskResponse);
        }

        return list;
    }

    public List<TaskResponseDTO> getMyTasks(Long engineerId) {

        List<TaskResponseDTO> list = new ArrayList<>();

        List<EnginnerTask> tasks =
                taskRepository.findByAssignedTo_Id(engineerId);

        for (EnginnerTask task : tasks) {

            String reason = null;

            List<TaskHistory> histories =
                    taskHistoryRepository
                            .findByTask_IdAndActionOrderByChangedAtDesc(
                                    task.getId(),
                                    "TASK_DELAYED"
                            );

            if (histories != null && !histories.isEmpty()) {
                reason = histories.get(0).getReason();
            }

            TaskResponseDTO response =
                    TaskResponseDTO.fromEntity(task, reason);

            list.add(response);
        }

        return list;
    }

    public TaskResponseDTO updateMyTask(
            Long taskId,
            Long engineerId,
            EnginnerTask updatedTask) {

        EnginnerTask task = taskRepository
                .findByIdAndAssignedTo_Id(taskId, engineerId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Task not found or not assigned to this engineer"
                        ));

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setStatus(updatedTask.getStatus());
        task.setPriority(updatedTask.getPriority());
        task.setDueDate(updatedTask.getDueDate());
        task.setCompletionNotes(updatedTask.getCompletionNotes());

        EnginnerTask savedTask = taskRepository.save(task);

        return TaskResponseDTO.fromEntity(savedTask, null);
    }

    @Transactional
    public void deleteMyTask(Long taskId, Long engineerId) {

        EnginnerTask task = taskRepository
                .findByIdAndAssignedTo_Id(taskId, engineerId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Task not found or not assigned to this engineer"
                        ));

        // First delete task history
        taskHistoryRepository.deleteByTask_Id(taskId);

        // Then delete task
        taskRepository.delete(task);
    }

    public TaskResponseDTO updateTaskStatus(
            Long taskId,
            Long engineerId,
            TaskStatusUpdateDTO dto) {

        EnginnerTask task = taskRepository
                .findByIdAndAssignedTo_Id(taskId, engineerId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Task not found or not assigned to this engineer"
                        ));

        task.setStatus(dto.getStatus());
        task.setCompletionNotes(dto.getCompletionNotes());
        task.setUpdatedAt(LocalDateTime.now());

        if (dto.getStatus() == TaskStatus.COMPLETED) {
            task.setCompletedAt(LocalDateTime.now());
        } else {
            task.setCompletedAt(null);
        }

        EnginnerTask savedTask = taskRepository.save(task);

        // Save the reason in TaskHistory when provided.
        if (dto.getReason() != null && !dto.getReason().isBlank()) {

            TaskHistory history = TaskHistory.builder()
                    .task(savedTask)
                    .previousStatus(task.getStatus())
                    .newStatus(dto.getStatus())
                    .action("TASK_STATUS_UPDATED")
                    .reason(dto.getReason())
                    .changedBy(String.valueOf(engineerId))
                    .build();

            taskHistoryRepository.save(history);
        }

        return TaskResponseDTO.fromEntity(savedTask, dto.getReason());
    }
}