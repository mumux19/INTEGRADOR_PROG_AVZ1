package com.Integrador.User.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import enums.UserStatus;

@JsonIgnoreProperties(ignoreUnknown = true)

public class UserDTO {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("email")
    private String email;

    @JsonProperty("status")
    private UserStatus status;

    public UserDTO() {}

    public UserDTO(Long id, String email, UserStatus status) {
        this.id = id;
        this.email = email;
        this.status = status;
    }


    public Long getId() { return id; }
    public String getEmail() { return email; }
    public UserStatus getStatus() { return status; }
}
