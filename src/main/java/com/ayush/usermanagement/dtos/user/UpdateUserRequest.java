package com.ayush.usermanagement.dtos.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateUserRequest(
        @Size(min = 3, max = 100, message = "firstName must be 3-100 characters")
        String firstName,

        @Size(min = 3, max = 100, message = "lastName must be 3-100 characters")
        String lastName,

        @Size(min = 3, max = 50, message = "email must be 3-50 characters")
        @Email(message = "email must be of valid format")
        String email
) { }
