package com.example.demo.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class User {
    @Positive(message = "ID must be a positive number")
    @NotNull(message="ID cannot be empty")
    @Min(100)
    @Max(99999)
    private int id;

    @NotBlank(message="Name cannot be empty")
    @Size(min=3, max=50, message="Name must contain between 3 and 30 characters")
    private String name;

    @NotBlank(message="Email cannot be empty")
    @Email(message="Provide a valid email")
    private String email;

    public User() {
    }

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
