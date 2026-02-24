package UseCase;

import exception.UserUseCaseException;
import model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import output.UserOutPut;
import usecase.RegistrarUsuarioUseCase;


import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RegistrarUsuarioUseCaseTest {

    @Mock
    UserOutPut userOutPut;

    @Test
    public void registrarUsuarioSuccess() {

        String email="Agustin@gmail.com";
        String password="1234AB";
        int expirationMinutes = 30;

        //no existe el email
        when(userOutPut.existsByEmail(email)).thenReturn(false);

        when(userOutPut.save(any(User.class))).thenReturn(true);


        RegistrarUsuarioUseCase useCase = new RegistrarUsuarioUseCase(userOutPut, expirationMinutes);

        //act
        User resultado = useCase.registrarUsuario(email,password);

        Assertions.assertNotNull(resultado);
        Assertions.assertEquals(email, resultado.getEmail());
        Assertions.assertNotNull(resultado.getActivationCode());
        Assertions.assertEquals("PENDING", resultado.getStatus().name());

    }

    @Test
    public void registrarUsuarioEmailExists() {

        String email="Agustin@gmail.com";
        String password="1234AB";

        when(userOutPut.existsByEmail(email)).thenReturn(true);
        int expirationMinutes = 30;

        RegistrarUsuarioUseCase useCase = new RegistrarUsuarioUseCase(userOutPut, expirationMinutes);

        Assertions.assertThrows(UserUseCaseException.class, () -> useCase.registrarUsuario(email,password));

    }

    @Test
    public void registrarUsuarioInvalidInput() {

        String email="Agustin@gmail.com";
        String password="1234AB";
        int expirationMinutes = 30;
        when(userOutPut.existsByEmail(email)).thenReturn(false);
        when(userOutPut.save(any(User.class))).thenReturn(false);

        RegistrarUsuarioUseCase useCase = new RegistrarUsuarioUseCase(userOutPut, expirationMinutes);

        Assertions.assertThrows(UserUseCaseException.class, () -> useCase.registrarUsuario(email, password));
    }

    @Test
    public void RegistrarUsuario_UsuarioDuplicado(){
       RegistrarUsuarioUseCase registrarUsuarioUseCase = new RegistrarUsuarioUseCase(userOutPut,30);

       when(userOutPut.existsByEmail("Agustin@gmail.com")).thenReturn(true);

       UserUseCaseException userUseCaseException= Assertions.assertThrows(UserUseCaseException.class, () -> { registrarUsuarioUseCase.registrarUsuario("Agustin@gmail.com", "1234AB");});

       verify(userOutPut,never()).save(any(User.class));


    }

    @Test
    public void RegistrarUsuario_AtributosInvalidos() {
        RegistrarUsuarioUseCase registrarUsuarioUseCase = new RegistrarUsuarioUseCase(userOutPut, 30);
        verify(userOutPut,never()).existsByEmail(any());
        verify(userOutPut,never()).save(any());
        Assertions.assertThrows(RuntimeException.class, () -> registrarUsuarioUseCase.registrarUsuario("", "1234AB"));
    }


}
