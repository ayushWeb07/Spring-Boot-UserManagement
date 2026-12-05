package com.ayush.usermanagement.dtos.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotBlank(message = "firstName is required")
        @Size(min = 3, max = 100, message = "firstName must be 3-100 characters")
        String firstName,

        @NotBlank(message = "lastName is required")
        @Size(min = 3, max = 100, message = "lastName must be 3-100 characters")
        String lastName,

        @NotBlank(message = "email is required")
        @Size(min = 3, max = 50, message = "email must be 3-50 characters")
        @Email(message = "email must be of valid format")
        String email
) { }
