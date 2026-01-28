package com.todopro.todo_pro.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.todopro.todo_pro.domain.Priority;
import com.todopro.todo_pro.domain.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskCreatedRequest {
    @NotBlank
    @Size(min = 3,max = 80)
    private String title;

    @NotBlank
    @Size(min = 10, max= 200)
    private String description;
    //Se usa Notnull como anotacion diciendo que debe existir dicho objeto, no es NotBlank: ya que esta es para cadenas
    //->
    @NotNull
    private Priority priority;
    //el estado viene por defecto desde la creacion del objeto tarea, en la clase: Task
    //-> status
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate; // fecha limite de la tarea


}
