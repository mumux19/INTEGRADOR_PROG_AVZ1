package UseCase;

import Config.ExpireUsersScheduler;
import enums.UserStatus;
import exception.UserUseCaseException;
import model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import output.UserOutPut;
import usecase.ExpireInactiveUsersUseCase;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExpireInactiveUsersUseCaseTest {
    @Mock
    UserOutPut userOutPut;

    @Test
    public void expireUserSucess(){
        User user1 = User.create("Agustin@gmail.com","12345AB","1234",30);
        User user2 = User.create("Agustin2@gmail.com","12345ABc","12345",30);

        //simulamos el while

        when(userOutPut.findExpiredPendingUsers(any(LocalDateTime.class)))
                .thenReturn(user1)
                .thenReturn(user2)
                .thenReturn(null);

        when(userOutPut.save(any(User.class))).thenReturn(true);

        ExpireInactiveUsersUseCase useCase = new ExpireInactiveUsersUseCase(userOutPut);

        // que no lanze excepciones
        Assertions.assertDoesNotThrow(() -> useCase.execute());

        //verificamos que los usuarios hayan cambiado su estado a expirado
        Assertions.assertEquals(UserStatus.EXPIRED, user1.getStatus());
        Assertions.assertEquals(UserStatus.EXPIRED, user2.getStatus());

        // Verificamos que se haya llamado al save para ambos usuarios
        verify(userOutPut).save(user1);
        verify(userOutPut).save(user2);
    }

    @Test
    public void expireUserSaveFails(){
        User user = User.create("Agustin@gmail.com","12345AB","1234",30);

        // Simulamos que el metodo findExpiredPendingUsers devuelve un usuario pendiente que ha expirado
        when(userOutPut.findExpiredPendingUsers(any(LocalDateTime.class))).thenReturn(user);

        //simulamos que el guardar falla
        when(userOutPut.save(any(User.class))).thenReturn(false);

        ExpireInactiveUsersUseCase useCase= new ExpireInactiveUsersUseCase(userOutPut);

        UserUseCaseException exception=Assertions.assertThrows(UserUseCaseException.class, ()-> useCase.execute());

        Assertions.assertEquals("Error al guardar el usuario expirado", exception.getMessage());

        verify(userOutPut).save(user);

    }

    @Test
    public void expireUsersNoUsersFound() {
        // Arrange
        //no creamos ninguna usuario porque simulamos que no hay usuarios en la BD

        when(userOutPut.findExpiredPendingUsers(any(LocalDateTime.class))).thenReturn(null);

        ExpireInactiveUsersUseCase useCase = new ExpireInactiveUsersUseCase(userOutPut);

        //no tira error
        Assertions.assertDoesNotThrow(() -> useCase.execute());

        // verificamos que no se haya llamado al metodo save porque no hay usuarios para expirar
        verify(userOutPut, never()).save(any(User.class));
    }
}


