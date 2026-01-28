package com.todopro.todo_pro.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserCreatedRequest {
    @NotBlank //Asegura que no se envie una peticion cone ste espacio en blanco
    @Size(min = 3, max = 60)// valida un min de 3 caracteres y un maximo de 60 en este campo
    private String name;//variable con la que se declarara en java

    @NotBlank
    @Email
    private String email;

}
