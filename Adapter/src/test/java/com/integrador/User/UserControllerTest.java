package com.integrador.User;

import com.Integrador.User.controller.ActivateUserRequest;
import com.Integrador.User.controller.RegisterUserRequest;
import com.Integrador.User.controller.UserController;
import com.Integrador.User.entity.UserDTO;
import enums.UserStatus;
import model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import usecase.RegistrarUsuarioUseCase;
import usecase.SendActivationCodeUseCase;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

    @Mock
    private RegistrarUsuarioUseCase registrarUsuarioUseCase;

    @Mock
    private SendActivationCodeUseCase sendActivationCodeUseCase;

    @InjectMocks
    private UserController userController;

    @Test
    void shouldRegisterUserSuccessfully() {
        // Arrange
        String email = "Agustin@gmail.com";
        String password = "12345ABC";

        RegisterUserRequest request = new RegisterUserRequest();
        request.setEmail(email);
        request.setPassword(password);

        User user = new User();
        user.setId(1L);
        user.setEmail(email);
        user.setStatus(UserStatus.ACTIVE);

        when(registrarUsuarioUseCase.registrarUsuario(email, password)).thenReturn(user);

        // Act
        ResponseEntity<UserDTO> response = userController.registerUser(request);

        // Assert
        Assertions.assertEquals(HttpStatus.CREATED, response.getStatusCode());
        Assertions.assertEquals("Agustin@gmail.com", response.getBody().getEmail());

        verify(registrarUsuarioUseCase).registrarUsuario(email, password);
    }

    @Test
    void shouldActivateUserSuccessfully() {
        // Arrange
        Long userId = 1L;
        String email = "Agustin@gmail.com";

        ActivateUserRequest request = new ActivateUserRequest();
        request.setEmail(email);

        User activatedUser = new User();
        activatedUser.setId(userId);
        activatedUser.setEmail(email);
        activatedUser.setActivationCode("123456");

        when(sendActivationCodeUseCase.sendCode(email)).thenReturn(activatedUser);

        // Act
        ResponseEntity<UserDTO> response = userController.activateUser(userId, request);

        // Assert
        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());

        verify(sendActivationCodeUseCase).sendCode(email);
    }
}
