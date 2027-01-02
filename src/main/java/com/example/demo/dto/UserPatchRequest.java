package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserPatchRequest {

    @Size(min = 3, max = 30,
            message = "Name must contain between 3 and 30 characters")
    @Pattern(regexp = ".*\\S.*",
        message = "Name cannot contain only whitespace")
    private String name;

    @Email(message = "Please provide a valid email address")
    private String email;

    // Generate getters and setters
    public void setName(String name){
        this.name = name;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public String getName(){
        return this.name;
    }
    public String getEmail(){
        return this.email;
    }
}