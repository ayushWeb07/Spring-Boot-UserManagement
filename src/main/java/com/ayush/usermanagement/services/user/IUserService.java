package com.ayush.usermanagement.services.user;

import com.ayush.usermanagement.dtos.user.CreateUserRequest;
import com.ayush.usermanagement.dtos.user.UserResponse;

public interface IUserService {
    UserResponse createUser(CreateUserRequest createUserRequest);
}
