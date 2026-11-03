package com.nagpurproperty.NagpurProperty.DTO.EngineerTask;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CreateTaskRequest {

    @NotBlank(message = "Task title is required")
    @Size(max = 150)
    private String title;

    @NotBlank(message = "Task description is required")
    @Size(max = 2000)
    private String description;

    private TaskPriority priority;

    @NotNull(message = "Due date is required")
    private LocalDate dueDate;

    @NotBlank(message = "Super Engineer name is required")
    private String assignedByName;

    @NotBlank(message = "Engineer name is required")
    private String assignedToName;
}