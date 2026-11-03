package com.nagpurproperty.NagpurProperty.DTO.EngineerTask;

import com.nagpurproperty.NagpurProperty.Entity.EnginnerTask;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskPriority;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
@Setter
public class TaskResponseDTO {

    private Long id;
    private String title;
    private String description;
    private TaskPriority priority;
    private TaskStatus status;
    private LocalDate dueDate;

    private String assignedByName;
    private String assignedToName;

    private String completionNotes;
    private String reason;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime completedAt;


    public static TaskResponseDTO fromEntity(
            EnginnerTask task,
            String delayReason) {

        return TaskResponseDTO.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .priority(task.getPriority())
                .status(task.getStatus())
                .dueDate(task.getDueDate())
                .assignedByName(task.getAssignedBy().getName())
                .assignedToName(task.getAssignedTo().getName())
                .completionNotes(task.getCompletionNotes())
                .reason(delayReason)
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .completedAt(task.getCompletedAt())
                .build();
    }


}