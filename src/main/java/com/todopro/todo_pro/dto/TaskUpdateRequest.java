package com.todopro.todo_pro.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.todopro.todo_pro.domain.Priority;
import com.todopro.todo_pro.domain.Status;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class TaskUpdateRequest {

    @Size(min = 3,max = 80)
    private String title;

    @Size(min = 10,max = 200)
    private String description;

    private Priority priority;
    private Status status;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;
}
