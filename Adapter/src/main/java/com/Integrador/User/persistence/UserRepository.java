package com.Integrador.User.persistence;

import com.Integrador.User.crud.UserCrud;
import com.Integrador.User.entity.UserData;
import com.Integrador.User.mapper.UserMapper;
import exception.UserException;
import model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import output.UserOutPut;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public class UserRepository implements UserOutPut {

    private final UserCrud userCrud;

    @Autowired
    public UserRepository(UserCrud userCrud) {
        this.userCrud = userCrud;
    }

    @Override
    public Boolean save(User user) {
        if (user == null) {
            throw new UserException("El usuario no puede ser null");

        }
        UserData userData = UserMapper.userMapperCoreData(user);
        userCrud.save(userData);
        return true;

    }

    @Override
    public Boolean existsByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new UserException("el correo no puede ser null o vacio");
        }
        return userCrud.existsByEmail(email);
    }

    @Override
    public User findById(Long id) {
        if (id == null) {
            throw new UserException("El id del usuario no puede ser null");
        }
        Optional<UserData> optional = userCrud.findById(id);
        return optional.map(UserMapper::userMapperDataCore).orElse(null);
    }

    @Override
    public Boolean existsById(Long id) {
        if (id == null) {
            throw new UserException("El id del usuario no puede ser null");
        }
        return userCrud.existsById(id);
    }

    @Override
    public User findByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new UserException("Email must be provided");
        }
        Optional<UserData> optional = userCrud.findByEmail(email);
        return optional.map(UserMapper::userMapperDataCore).orElse(null);
    }

    @Override
    public User findExpiredPendingUsers(LocalDateTime currentTime) {
        if (currentTime == null) {
            throw new UserException("la hora actual no puede ser null");
        }

        Optional<UserData> optional = userCrud.findFirstExpiredPending(currentTime);
        return optional.map(UserMapper::userMapperDataCore).orElse(null);    }


}
