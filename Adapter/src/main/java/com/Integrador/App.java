package com.Integrador;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling //activa el job
public class App {
        public static void main(String[] args) {
            org.springframework.boot.SpringApplication.run(App.class, args);
        }
}
