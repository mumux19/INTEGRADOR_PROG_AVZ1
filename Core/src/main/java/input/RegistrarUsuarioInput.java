package input;

import model.User;

public interface RegistrarUsuarioInput {
    User registrarUsuario(String mail,String password);

}
