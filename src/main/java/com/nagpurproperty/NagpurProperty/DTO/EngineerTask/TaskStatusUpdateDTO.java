package com.nagpurproperty.NagpurProperty.DTO.EngineerTask;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TaskStatusUpdateDTO {

    private TaskStatus status;
    private String completionNotes;
    private String reason;
    private LocalDateTime updatedAt;
    private LocalDateTime completedAt;
}