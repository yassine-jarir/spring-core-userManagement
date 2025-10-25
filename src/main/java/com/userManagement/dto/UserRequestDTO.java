package com.userManagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRequestDTO {

    @NotBlank(message = "name must not be empty")
    @Size(min = 3, max = 20, message = "invalid name .")
    private String name;

    @NotBlank(message = "email must not be empty")
    @Email(message = "invalid email format.")
    private String email;

    @NotBlank(message = "password must not be empty")
    @Size(min = 6, max = 30 ,  message = "password not valid.")
    private String password;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}