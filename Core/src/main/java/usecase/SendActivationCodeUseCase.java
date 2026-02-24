package usecase;

import exception.UserUseCaseException;
import input.SendActivateCodeInput;
import model.User;
import output.UserOutPut;

public class SendActivationCodeUseCase implements SendActivateCodeInput {
    private final UserOutPut userOutPut;
    private final int expiresInMinutes;

    public SendActivationCodeUseCase(UserOutPut userOutPut, int expiresInMinutes) {
        this.userOutPut = userOutPut;
        this.expiresInMinutes = expiresInMinutes;
    }



    @Override
    public User sendCode(String email) {
        //buscarUsuarioPorEmail

        User user= userOutPut.findByEmail(email);
        if(user==null){
            throw new UserUseCaseException("Usuario no encontrado");
        }

        //generar un nuevo codigo de activacion aleatorio
        String newCode=java.util.UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        //Actualizo el codigo y verifco si es ACTIVE o EXPIRED
        user.regenerateActivationCode(newCode, expiresInMinutes);


        // guardar el usuario actualizado

        if(!userOutPut.save(user)){
            throw new UserUseCaseException("Error al guardar el usuario");
        }
        return user;


    }

}
