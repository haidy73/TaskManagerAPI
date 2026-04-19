package com.example.task_api.DTOs;
import java.time.LocalDateTime;

import jakarta.validation.constraints.*;

public record TaskDTO(

    @NotBlank(message="Title is required")
    @Size(max = 100, message = "Title must be under 100 characters")
    String title, 

    String description, 

    Boolean isCompleted,

    @FutureOrPresent(message = "Due date cannot be in the past")
    LocalDateTime dueDate

) {}
