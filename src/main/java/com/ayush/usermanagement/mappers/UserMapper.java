package com.ayush.usermanagement.mappers;

import com.ayush.usermanagement.dtos.user.CreateUserRequest;
import com.ayush.usermanagement.dtos.user.UserResponse;
import com.ayush.usermanagement.entities.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserEntity toEntity(CreateUserRequest createUserRequest) {
        UserEntity userEntity= new UserEntity();
        userEntity.setFirstName(createUserRequest.firstName());
        userEntity.setLastName(createUserRequest.lastName());
        userEntity.setEmail(createUserRequest.email());

        return userEntity;
    }

    public UserResponse toResponseDto(UserEntity userEntity) {
        return new UserResponse(
            userEntity.getId(),
            userEntity.getFirstName(),
            userEntity.getLastName(),
            userEntity.getEmail()
        );
    }
}
