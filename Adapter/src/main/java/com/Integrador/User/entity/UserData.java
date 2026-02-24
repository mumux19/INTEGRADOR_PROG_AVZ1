package com.Integrador.User.entity;

import enums.UserStatus;
import jakarta.persistence.*;
import model.User;

import java.time.LocalDateTime;

@Entity
@Table(name="users")
@SequenceGenerator(name="user_seq",sequenceName = "user_seq", allocationSize = 1)

public class UserData {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq")
    @Column(name = "id")
    private Long id;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "activationCode")
    private String activationCode;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private UserStatus status;
     //para saber que usuarios han expirados y necesitamos una fecha para compararlos
    @Column(name = "createdAt", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public UserData() {
    }

    public UserData(Long id, String email, String password, String activationCode, UserStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.activationCode = activationCode;
        this.status = status;
        this.createdAt = createdAt;
    }

    // FACTORY METHOD corregido
    public static UserData createUserData(User user) {
        if (user == null) return null;

        return new UserData(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                user.getActivationCode(),
                user.getStatus(),
                user.getCreateAt()
        );
    }


    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getActivationCode() { return activationCode; }
    public UserStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setId(Long id) { this.id = id; }



}
