package UseCase;

import enums.UserStatus;
import exception.UserException;
import exception.UserUseCaseException;
import model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import output.UserOutPut;
import usecase.SendActivationCodeUseCase;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SendActivationCodeUseCaseTest {
    @Mock
    UserOutPut userOutPut;

    @Test
    public void sendActivationCodeSuccess() {

        String email="Agustin@gmail.com";

        //creo un usuario con codigo viejo
        User user = User.create(email, "1234AB", "123", 30);

        when(userOutPut.findByEmail(email)).thenReturn(user);
        when(userOutPut.save(any(User.class))).thenReturn(true);

        SendActivationCodeUseCase useCase= new SendActivationCodeUseCase(userOutPut,30);

        User resultado= useCase.sendCode(email);

        Assertions.assertNotNull(resultado);

        //verifico que el codigo de activacion se haya actualizado osea que no sea 123
        Assertions.assertNotEquals("123", resultado.getActivationCode());
        Assertions.assertEquals(UserStatus.PENDING,resultado.getStatus());

        verify(userOutPut).save(user);
    }

    @Test
    public void sendCodeUserExpired() {
        // Arrange
        String email = "Agustin@gmail.com";
        User user = User.create(email, "12345AB", "123", 30);

        //expiramos el usuario
        user.expire();

        when(userOutPut.findByEmail(email)).thenReturn(user);

        SendActivationCodeUseCase useCase = new SendActivationCodeUseCase(userOutPut, 30);

        // Act & Assert
        UserException exception = Assertions.assertThrows(UserException.class, () -> useCase.sendCode(email));
        Assertions.assertEquals("El usuario ya expiró, debe registrarse nuevamente", exception.getMessage());

        verify(userOutPut, never()).save(any(User.class));
    }

    @Test
    public void sendCodeUserAlreadyActive() {
        // Arrange
        String email = "Agustin@gmail.com";
        User user = User.create(email, "1234AB", "123", 30);

        user.activate("123");

        when(userOutPut.findByEmail(email)).thenReturn(user);

        SendActivationCodeUseCase useCase = new SendActivationCodeUseCase(userOutPut, 30);

        // Act & Assert
        UserException exception = Assertions.assertThrows(UserException.class, () ->
                useCase.sendCode(email)
        );
        Assertions.assertEquals("El usuario ya está activo, no necesita código de activacion", exception.getMessage());

        // Aseguramos que NO se guardó nada
        verify(userOutPut, never()).save(any(User.class));
    }

    @Test
    public void sendCodeUserNotFound() {

        String email = "Agustin@gmail.com";
        when(userOutPut.findByEmail(email)).thenReturn(null);

        SendActivationCodeUseCase useCase = new SendActivationCodeUseCase(userOutPut, 30);

        // Act & Assert
        UserUseCaseException exception = Assertions.assertThrows(UserUseCaseException.class, () -> useCase.sendCode(email));
        Assertions.assertEquals("Usuario no encontrado", exception.getMessage());
    }

    @Test
    public void sendCodeFailSave() {
        // Arrange
        String email = "Agustin@gmail.com";
        User user = User.create(email, "1234AB", "123", 30);

        when(userOutPut.findByEmail(email)).thenReturn(user);

        when(userOutPut.save(any(User.class))).thenReturn(false);

        SendActivationCodeUseCase useCase = new SendActivationCodeUseCase(userOutPut, 30);

        // Act & Assert
        UserUseCaseException exception = Assertions.assertThrows(UserUseCaseException.class, () ->
                useCase.sendCode(email)
        );
        Assertions.assertEquals("Error al guardar el usuario", exception.getMessage());
    }

}
