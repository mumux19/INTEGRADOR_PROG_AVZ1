package com.Integrador.User.controller;

import com.Integrador.User.entity.UserDTO;
import input.RegistrarUsuarioInput;
import input.SendActivateCodeInput;
import model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final RegistrarUsuarioInput registrarUsuarioInput;
    private final SendActivateCodeInput sendActivateCodeInput;

    public UserController(RegistrarUsuarioInput registrarUsuarioInput, SendActivateCodeInput sendActivateCodeInput) {
        this.registrarUsuarioInput = registrarUsuarioInput;
        this.sendActivateCodeInput = sendActivateCodeInput;
    }


    //registrar usuario
    @PostMapping
    public ResponseEntity<UserDTO> registerUser(@RequestBody RegisterUserRequest requestUser) {

        User user = registrarUsuarioInput.registrarUsuario(requestUser.getEmail(), requestUser.getPassword());

        // Mapeamos a DTO para ocultar la contraseña en la respuesta
        UserDTO responseDTO = mapToDTO(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PostMapping("/{id}/activation")
    public ResponseEntity<UserDTO> activateUser(
            @PathVariable Long id,
            @RequestBody ActivateUserRequest request) {

        User activatedUser = sendActivateCodeInput.sendCode(request.getEmail());

        UserDTO responseDTO = mapToDTO(activatedUser);

        return ResponseEntity.ok(responseDTO);
    }


    private UserDTO mapToDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getEmail(),
                user.getStatus()
        );
    }
}
