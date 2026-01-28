package com.todopro.todo_pro.controller;

import com.todopro.todo_pro.domain.Status;
import com.todopro.todo_pro.dto.UserCreatedRequest;
import com.todopro.todo_pro.dto.UserResponse;
import com.todopro.todo_pro.service.TaskService;
import com.todopro.todo_pro.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    //Creacion de usuario
    @PostMapping// no tiene ruta explicita, pero por default contiene la ruta base definida
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserCreatedRequest req){
        //Respuesta con estado de creacion http
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(req));
    }

    //Obtener usuario por id
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long userId){
        return ResponseEntity.ok(userService.getUser(userId));
    }

}
