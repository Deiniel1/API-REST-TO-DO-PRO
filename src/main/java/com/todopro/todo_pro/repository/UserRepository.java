package com.todopro.todo_pro.repository;

import com.todopro.todo_pro.domain.Task;
import com.todopro.todo_pro.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {//User Y Long son la entidad y el tipo de dato id con el que trabajara jpa
    Optional<User> findByEmail(String email);//este metodo retorna un email, manejando con optional posibles casos null evitando romper el codigo en tiempo de ejecucion
}
