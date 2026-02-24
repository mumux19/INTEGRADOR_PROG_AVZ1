package com.Integrador.User.mapper;

import com.Integrador.User.entity.UserData;
import model.User;

public class UserMapper {

    public static UserData userMapperCoreData(User user) {
        if (user == null) {
            return null;
        }

        return UserData.createUserData(user);
    }

    public static User userMapperDataCore(UserData userData) {
        if (userData == null) {
            return null;
        }

        // Aquí usamos el metodo restore() o el constructor completo de tu clase User de dominio
        // (Ajusta los parámetros según cómo tengas tu constructor en la clase User)
        return new User(
                userData.getId(),
                userData.getEmail(),
                userData.getPassword(),
                userData.getActivationCode(),
                userData.getStatus(),
                userData.getCreatedAt()
        );
    }
}
