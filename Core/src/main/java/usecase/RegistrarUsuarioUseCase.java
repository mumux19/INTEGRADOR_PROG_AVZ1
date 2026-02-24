package usecase;

import exception.UserException;
import exception.UserUseCaseException;
import input.RegistrarUsuarioInput;
import model.User;
import output.UserOutPut;

public class RegistrarUsuarioUseCase implements RegistrarUsuarioInput {
    private final UserOutPut userOutPut;
    private final int expirationMinutes;

    public RegistrarUsuarioUseCase(UserOutPut userOutPut, int expirationMinutes) {

        this.userOutPut = userOutPut;
        this.expirationMinutes = expirationMinutes;
    }



    @Override
    public User registrarUsuario(String email, String password) {
        if(userOutPut.existsByEmail(email)) {
            throw new UserUseCaseException("El email ya existe");
        }
        String activationCode = "1234AB"; //Genero el código de activación
        User user = User.create(email, password, activationCode, expirationMinutes);    //Creo  el usuario

        if(!userOutPut.save(user)){
            throw new UserUseCaseException("Error al guardar el usuario");

        }
        //guardamos el usuario con el ID
        User usuarioGuardado = userOutPut.findByEmail(email);

        return usuarioGuardado;
    }
}
