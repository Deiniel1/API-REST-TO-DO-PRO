package com.todopro.todo_pro.controller;

import com.todopro.todo_pro.dto.TaskCreatedRequest;
import com.todopro.todo_pro.dto.TaskResponse;
import com.todopro.todo_pro.dto.TaskUpdateRequest;
import com.todopro.todo_pro.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/tasks")
@RequiredArgsConstructor

public class TaskController {

    private final TaskService taskService;

    //Creacion de la tarea, segun la regla de negocio no se puede crear tarea sin la existencia de un usuario para la misma
    @PostMapping
    ResponseEntity<TaskResponse> createTask(@PathVariable Long userId,
                                            @Valid @RequestBody TaskCreatedRequest req){
        //Se retorna la respuesta de la entidad con el estado http
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(userId,req));
    }
    //Obtener tarea
    @GetMapping("/{taskId}")
    public ResponseEntity<TaskResponse> getTask(@PathVariable Long userId, @PathVariable Long taskId){
        return ResponseEntity.ok(taskService.getTask(userId,taskId));
    }
    //Obtener tareas asociadas a un usuario
    @GetMapping
    public List<TaskResponse> getTasks(@PathVariable Long userId){
        return taskService.getTasks(userId);
    }
    //Actualizacion parcial
    @PatchMapping("/{taskId}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long userId, @PathVariable Long taskId,
                                                   @Valid @RequestBody TaskUpdateRequest req){
        return ResponseEntity.ok(taskService.updateTask(userId,taskId,req));
    }
    //Eliminar tarea por id
    @DeleteMapping("/{taskId}")
    public ResponseEntity<TaskResponse> deleteTask(@PathVariable Long userId, @PathVariable Long taskId){
        taskService.deleteTask(userId, taskId);
        return ResponseEntity.noContent().build();
    }
    //Completar tarea
    @PostMapping("/{taskId}/complete")
    public ResponseEntity<TaskResponse> completeTask (@PathVariable Long userId, @PathVariable Long taskId){
        return ResponseEntity.ok(taskService.completeTask(userId, taskId));
    }
}
