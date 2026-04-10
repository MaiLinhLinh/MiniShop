package com.minishop.dto;

/**
 * DTO nhận body của POST /login
 */
public class LoginRequest {

    private String username;

    public LoginRequest() {}

    public LoginRequest(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
