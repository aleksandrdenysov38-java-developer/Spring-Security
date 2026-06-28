package com.example.App.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public class UserDto {
    @NotEmpty(message = "Name shouldn't be empty")
    private String name;

    @NotEmpty(message = "Email shouldn't be empty")
    @Email(message = "Incorrect email format")
    private String email;

    @NotEmpty(message = "Phone number shouldn't be empty")
    private String phone;

    @NotEmpty(message = "Password shouldn't be empty")
    private String password;


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
