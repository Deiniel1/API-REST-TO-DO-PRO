package com.todopro.todo_pro.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;//id de tareas

    @ManyToOne(optional = false,fetch=FetchType.LAZY)//crea clave foranea e integridad referencial uno a muchos
    @JoinColumn(name="user_id")//se crea espacio para la clave foranea en una columna de la tabla
    private User user;

    @Column(nullable = false, length = 80)
    private String title;

    @Column(length = 200)
    String description;
    //Nivel de prioridad de la tarea
    @Enumerated(EnumType.STRING)//la anotacion le dice a jpa que mapee un enum a la base de datos como texto
    @Column(nullable = false)//la columna debe estar completa no puedee guardarse una tarea sin su nivel de prioridad
    private Priority priority;//instancia de la clase que contiene el enum
    //estado de la tarea
    @Enumerated(EnumType.STRING)//Mapeo de enuma texto para la BD
    @Column(nullable = false)//no puede ser vacio
    private Status status = Status.PENDING;//estado por default en enum

    private LocalDate dueDate;//crea una fecha con caducidad

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updateAt;

    @Column(nullable = false)
    private boolean deleted = false;

    @PrePersist
    public void prePersist(){
        createdAt = LocalDateTime.now();
        updateAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate(){
        updateAt = LocalDateTime.now();
    }


}
