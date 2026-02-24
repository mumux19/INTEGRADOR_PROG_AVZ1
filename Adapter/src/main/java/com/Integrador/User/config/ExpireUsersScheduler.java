package com.Integrador.User.config;

import input.ExpireInactiveUsersInput;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
@Component
public class ExpireUsersScheduler {

    private final ExpireInactiveUsersInput expireInactiveUsersInput;

    public ExpireUsersScheduler(ExpireInactiveUsersInput expireInactiveUsersInput) {
        this.expireInactiveUsersInput = expireInactiveUsersInput;
    }
    //0 0 * * * * para que se ejecute cada hora
    @Scheduled(cron = "*/10 * * * * *")
    public void run() {
        System.out.println("Ejecutando Job de expiración de usuarios");
        expireInactiveUsersInput.execute();
    }

}
