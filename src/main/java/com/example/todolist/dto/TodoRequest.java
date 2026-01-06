package com.example.todolist.dto;

import com.example.todolist.model.Todo.Priority;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TodoRequest {

    @NotBlank(message = "Title is mandatory")
    private String title;

    private String description;
    private boolean completed;
    private LocalDateTime dueDate;
    private Priority priority;
}