package model;

import enums.UserStatus;
import exception.UserException;

import java.time.LocalDateTime;

public class User {
    private Long id;
    private String password;
    private String email;
    private UserStatus status;
    private String activationCode;
    private LocalDateTime createdAt;
    private LocalDateTime activationExpiresAt;

    private User(String email, String password, String activationCode, LocalDateTime activationExpiresAt) {
        this.email = email.trim();
        this.password = password.trim();
        this.activationCode = activationCode.trim();
        this.activationExpiresAt = activationExpiresAt;
        this.status = UserStatus.PENDING; // Los nuevos usuarios inician en PENDING
        this.createdAt = LocalDateTime.now();
    }
    //contructor para mapper
    public User( Long id, String email,String password , String activationCode, UserStatus status,LocalDateTime createdAt) {
        this.password = password;
        this.id = id;
        this.email = email;
        this.status = status;
        this.activationCode = activationCode;
        this.createdAt = createdAt;
    }

    public User() {
    }

    public static User create(String email, String password, String activationCode, int expirationMinutes ) {

        if (email == null || email.isBlank()) {
            throw new UserException("El email no debe ser nulo o vacío");
        }

        if(password==null || password.isBlank()){
            throw new UserException("La contraseña no debe ser nula o vacía");
        }

        if (activationCode==null || activationCode.isBlank()) {
            throw new UserException("No hay un código de activación asignado");
        }

        LocalDateTime expiresAt = LocalDateTime.now().plusMinutes(expirationMinutes); //calcula cuando dejara de ser valido el codigo de activacion

        return new User(email, password, activationCode, expiresAt);
    }



    // Métodos de negocio (Comportamiento)
    public void activate(String code) {


        if (!this.status.equals(UserStatus.PENDING)) {
            throw new UserException("El usuario ya está activo");
        }
        if (this.activationExpiresAt.isBefore(LocalDateTime.now())) {
            this.status = UserStatus.EXPIRED;
            throw new UserException("El código de activación ha expirado");
        }
        if (!this.activationCode.equals(code)) {
            throw new UserException("Código de activación incorrecto");
        }

        this.status = UserStatus.ACTIVE;
        this.activationCode = null; // Limpiamos el código una vez usado
    }

    public void expire() {
        if (this.status == UserStatus.PENDING) {
            this.status = UserStatus.EXPIRED;
        }
    }

    //metodo para regenar el codigo de activacion
    public void regenerateActivationCode(String newCode, int expirationMinutes) {
        if(this.status==UserStatus.ACTIVE){
            throw new UserException("El usuario ya está activo, no necesita código de activacion");

        }

        if(this.status==UserStatus.EXPIRED){
            throw new UserException("El usuario ya expiró, debe registrarse nuevamente");
        }

        this.activationCode=newCode;
        this.activationExpiresAt= LocalDateTime.now().plusMinutes(expirationMinutes);

    }



    public UserStatus getStatus() { return status; }


    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getActivationCode() {
        return activationCode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long userId) {
        this.id = userId;
    }

    public LocalDateTime getCreateAt() {
        return createdAt;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setStatus(UserStatus status) {
        this.status =status;
    }

    public void setActivationCode(String activationCode) {
        this.activationCode = activationCode;
    }
}
