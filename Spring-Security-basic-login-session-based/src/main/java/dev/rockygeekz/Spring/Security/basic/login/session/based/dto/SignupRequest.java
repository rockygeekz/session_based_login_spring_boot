package dev.rockygeekz.Spring.Security.basic.login.session.based.dto;

import lombok.Data;

@Data
public class SignupRequest {
    private String username;
    private String password;
}
