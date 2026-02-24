package usecase;

import exception.UserUseCaseException;
import input.ExpireInactiveUsersInput;
import model.User;
import output.UserOutPut;

import java.time.LocalDateTime;

public class ExpireInactiveUsersUseCase implements ExpireInactiveUsersInput {
    private final UserOutPut userOutPut;

    public ExpireInactiveUsersUseCase(UserOutPut userOutPut) {
        this.userOutPut = userOutPut;
    }


    @Override
    public void execute() {

        LocalDateTime HoraActual = LocalDateTime.now();

        //buscamos el primero usuario pendiente que haya expirado
        User userExpired= userOutPut.findExpiredPendingUsers(HoraActual);

        //pregunto con una condicion si el usuario a expirado y entramos
        while (userExpired!=null){
            userExpired.expire();//lo hago expirar

            boolean saved= userOutPut.save(userExpired);
            //Ahora si no se pudo guardar cortamos la ejecucion para evitar un bucle infinito
            //lo hacemos con un if
            if (!saved){
                throw new UserUseCaseException("Error al guardar el usuario expirado");
            }

            //buscamos el siguiente usuario pendiente que haya expirado
            userExpired=userOutPut.findExpiredPendingUsers(HoraActual);
        }
    }
}
