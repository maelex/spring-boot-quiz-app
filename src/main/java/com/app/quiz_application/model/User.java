package com.app.quiz_application.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class User {
    // users attribute - instaces variables
    @Size(min=6, message = "El username debe tener una logitud minima de 6 caracteres")
    @NotBlank(message = "El username no puede estar vacio")
    private String username;

    @Email(message = "Fomato de email incorrecto")
    @NotBlank
    private String email;

    @Size(min=6, message = "El Password debe contener al menos 6 caracteres")
    @NotBlank
    private String password;

    @NotBlank
    private String role;

    // constructor
    public User(){}
    public User(String username, String email, String password, String role){
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Getters & Setters
    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }
    @Override
    public String toString() {
        return "User [username=" + username + ", email=" + email + ", role=" + role + "]";
    }
    
    
}
