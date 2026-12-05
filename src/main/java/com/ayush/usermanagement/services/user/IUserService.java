package com.ayush.usermanagement.services.user;

import com.ayush.usermanagement.dtos.user.CreateUserRequest;
import com.ayush.usermanagement.dtos.user.UpdateUserRequest;
import com.ayush.usermanagement.dtos.user.UserResponse;

import java.util.List;

public interface IUserService {
    UserResponse createUser(CreateUserRequest createUserRequest);
    UserResponse getUserById(Long id);
    List<UserResponse> getAllUsers();
    UserResponse updateUser(Long id, UpdateUserRequest updateUserRequest);
    void deleteUser(Long id);
}
