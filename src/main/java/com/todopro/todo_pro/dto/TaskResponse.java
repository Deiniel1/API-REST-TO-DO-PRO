package com.todopro.todo_pro.dto;

import com.todopro.todo_pro.domain.Priority;
import com.todopro.todo_pro.domain.Status;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private Priority priority;
    private Status status;
    private LocalDate dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updateAt;
}
