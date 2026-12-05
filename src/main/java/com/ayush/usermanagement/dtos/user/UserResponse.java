package com.ayush.usermanagement.dtos.user;

import java.io.Serializable;

/**
 * DTO for {@link com.ayush.usermanagement.entities.UserEntity}
 */
public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email) implements Serializable { }