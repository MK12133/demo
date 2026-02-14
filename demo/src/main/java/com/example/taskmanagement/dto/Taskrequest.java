package com.example.taskmanagement.dto;

import com.example.taskmanagement.model.Task.TaskStatus;
import com.example.taskmanagement.model.Task.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Taskrequest {
    @NotBlank(message = "Title is required")
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDateTime dueDate;
}
