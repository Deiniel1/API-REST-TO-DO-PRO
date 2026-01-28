package com.todopro.todo_pro.service;

import com.todopro.todo_pro.domain.Status;
import com.todopro.todo_pro.domain.Task;
import com.todopro.todo_pro.domain.User;
import com.todopro.todo_pro.dto.*;
import com.todopro.todo_pro.repository.TaskRepository;
import com.todopro.todo_pro.repository.UserRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Service
@RequiredArgsConstructor// crea el contructor para declarar las constantes de inyeccion de dependencias
@Transactional
public class TaskService {
    private final TaskRepository taskRepository;// dependencias de task
    private final UserRepository userRepository;


    //Crear tarea
    public TaskResponse createTask(Long userId, @Valid TaskCreatedRequest req){
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found in the Data base"));
        //Este condicional es una regla de negocio, procesa la fecha y valida ya vencio(no valida) sobre el presente
        if (req.getDueDate()!= null && req.getDueDate().isBefore(LocalDate.now())){
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "dueDate cannot be before today");
        }

        Task task = Task.builder()
                .user(user)//usuario a asociar con la tarea
                .title(req.getTitle())// titulo de la tarea
                .description(req.getDescription())//descripcion de la tarea
                .priority(req.getPriority())//novel de prioridad de la tarea
                .status(Status.PENDING)// estado por defecto de la tarea
                .dueDate(req.getDueDate())//fecha en que caduca la tarea
                .deleted(false)//marca logica: no esta eliminado
                .build();// contruccion de la entidad task
        taskRepository.save(task);
        return toTaskResponse(task);
    }
    //Obtener tarea
    public TaskResponse getTask(Long userId, Long taskId){
        Task task = taskRepository.findByUserIdAndIdAndDeletedFalse(userId,taskId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Task not found or does not belong to user"));
        return toTaskResponse(task);
    }
    //Obtener tareas asociadas a un usuario
    public List<TaskResponse> getTasks(Long userId){
        return taskRepository.findAllByUserIdAndDeletedFalse(userId)
                .stream()
                .map(this::toTaskResponse)
                .toList();

    }
    //Eliminar tarea (soft delete)
    public void deleteTask(Long userId, Long taskId){
        Task task = taskRepository.findByUserIdAndIdAndDeletedFalse(userId,taskId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Task not found or does not belong to user"));
        task.setDeleted(true);
        taskRepository.save(task);
    }
    // Actualizar tarea
    public TaskResponse updateTask(Long userId, Long taskId, @Valid TaskUpdateRequest req){
        Task task = taskRepository.findByUserIdAndIdAndDeletedFalse(userId,taskId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Task not found or does not belog to user"));
        //valida regla de negocio
        boolean isDone = task.getStatus() == Status.DONE;
        if (req.getDueDate()!= null && req.getDueDate().isBefore(LocalDate.now())){
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,"dueDate cannot be before today");
        }
        //validaciones
        if (req.getTitle()!=null){
            //espacios optimos para el titulo
            if (isDone) throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,"Cannot edit title when task is Done");
            if (req.getTitle().length()<3 || req.getTitle().length()>80){
                throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,"Title must be 3 to 80 characters");
            }
            boolean existsActive = taskRepository.existsByUserIdAndTitleAndDeletedFalseAndStatusNot(
                    userId, req.getTitle(), Status.DONE);
            //regla de negocio
            if (existsActive && !req.getTitle().equals(task.getTitle())){
                throw new ResponseStatusException(HttpStatus.CONFLICT,"Active task with same title already exists for user");
            }
            // solo se cambia el titulo si no es un duplicado activo
            task.setTitle(req.getTitle());
        }
        if (req.getDescription()!=null){
            if (isDone) throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,"cannot edit description when task is DONE");
            if (req.getDescription().length()>200){
                throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,"Description must be at most 200 characters");
            }
            task.setDescription(req.getDescription());
        }
        if (req.getPriority()!=null){
            task.setPriority(req.getPriority());
        }
        if (req.getDueDate()!=null){
            task.setDueDate(req.getDueDate());
        }
        if (req.getStatus()!=null){
            if (req.getStatus()==Status.DONE){
                if (task.getTitle()==null||task.getTitle().length()<3||task.getTitle().length()>80){
                    throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,"Cannot mark DONE with invalid title");
                }
            }
            task.setStatus(req.getStatus());
        }
        taskRepository.save(task);
        return toTaskResponse(task);
    }
    // Completar tarea
    public TaskResponse completeTask(Long userId,Long taskId){
        Task task = taskRepository.findByUserIdAndIdAndDeletedFalse(userId, taskId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,"Task not found or does not belong to user"));
        if (task.getTitle() == null || task.getTitle().length()<3|| task.getTitle().length()>80){
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,"Cannot mark DONE with invalid title");
        }
        task.setStatus(Status.DONE);
        taskRepository.save(task);
        return toTaskResponse(task);

    }
    //Helpers
    private TaskResponse toTaskResponse(Task t) {
        return TaskResponse.builder()
                .id(t.getId())
                .title(t.getTitle())
                .description(t.getDescription())
                .priority(t.getPriority())
                .status(t.getStatus())
                .dueDate(t.getDueDate())
                .createdAt(t.getCreatedAt())
                .updateAt(t.getUpdateAt())
                .build();
    }


}
