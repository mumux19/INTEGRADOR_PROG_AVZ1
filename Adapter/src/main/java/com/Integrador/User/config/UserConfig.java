package com.Integrador.User.config;

import com.Integrador.User.persistence.UserRepository;
import input.ExpireInactiveUsersInput;
import input.SendActivateCodeInput;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import output.UserOutPut;
import usecase.ExpireInactiveUsersUseCase;
import usecase.RegistrarUsuarioUseCase;
import usecase.SendActivationCodeUseCase;

@Configuration
@SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")

public class UserConfig {
    @Bean
    public RegistrarUsuarioUseCase registrarUsuarioInput(UserOutPut userOutput) {
        return new RegistrarUsuarioUseCase(userOutput, 15);
    }

    @Bean
    public SendActivateCodeInput sendActivateCodeInput(UserOutPut userOutput) {
        //ejemplo de que el tiempo es de 15 minutos
        return new SendActivationCodeUseCase(userOutput, 15);
    }

    @Bean
    public ExpireInactiveUsersInput expireInactiveUsersInput(UserRepository userRepository) {

        return new ExpireInactiveUsersUseCase(userRepository);
    }

}
