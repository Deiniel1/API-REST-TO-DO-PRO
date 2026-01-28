package com.todopro.todo_pro.service;

import com.todopro.todo_pro.domain.User;
import com.todopro.todo_pro.dto.UserCreatedRequest;
import com.todopro.todo_pro.dto.UserResponse;
import com.todopro.todo_pro.repository.UserRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final UserRepository userRepository;// dependencias de user

    //Crear usuario
    public UserResponse createUser(@Valid UserCreatedRequest req){
        if(userRepository.findByEmail(req.getEmail()).isPresent()){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        User user = User.builder()
                .name(req.getName())
                .email(req.getEmail())
                .build();
        userRepository.save(user);
        return toUserResponse(user);
    }
    // Obtener usuario
    public UserResponse getUser(Long userId){
        User user = userRepository.findById(userId)// validacion de existencia de usuario
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return toUserResponse(user);// si existe lo devuelve por merido del dto reponse, si no arroja la exception
    }
//Helper
    private UserResponse toUserResponse(User u){
        //Objeto respuesta a la peticion, copia la info de el objeto entidad, para no exponerlo directamente
        return UserResponse.builder()
                .id(u.getId())
                .name(u.getName())
                .email(u.getEmail())
                .build();
    }

}
