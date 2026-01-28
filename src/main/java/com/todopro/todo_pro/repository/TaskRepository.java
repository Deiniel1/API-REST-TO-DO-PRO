package com.todopro.todo_pro.repository;

import com.todopro.todo_pro.domain.Status;
import com.todopro.todo_pro.domain.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository <Task,Long>, JpaSpecificationExecutor<Task> {//specification, permite hacer querys dinamicas
    Optional<Task> findByUserIdAndIdAndDeletedFalse(Long UserId, Long TaskId);//dice que una tarea puede existir o no segun el nombre del metodo(reglas de negocio)
    //valida si existe un usuario con titulo que no haya sido eliminado fuera de DONE
    boolean existsByUserIdAndTitleAndDeletedFalseAndStatusNot(Long userId, String title, Status status);
    List<Task> findAllByUserIdAndDeletedFalse(Long userId);


}
