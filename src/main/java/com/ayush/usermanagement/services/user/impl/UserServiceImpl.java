package com.ayush.usermanagement.services.user.impl;

import com.ayush.usermanagement.dtos.user.CreateUserRequest;
import com.ayush.usermanagement.dtos.user.UpdateUserRequest;
import com.ayush.usermanagement.dtos.user.UserResponse;
import com.ayush.usermanagement.entities.UserEntity;
import com.ayush.usermanagement.exceptions.ResourceNotFoundException;
import com.ayush.usermanagement.mappers.UserMapper;
import com.ayush.usermanagement.repositories.UserRepository;
import com.ayush.usermanagement.services.user.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse createUser(CreateUserRequest createUserRequest) {
        UserEntity newUser= this.userMapper.toEntity(createUserRequest);
        UserEntity savedUser= this.userRepository.save(newUser);
        return this.userMapper.toResponseDto(savedUser);
    }

    @Override
    public UserResponse getUserById(Long id) {
        UserEntity existingUser= this.userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Such user not found with id: %s", id)));

        return this.userMapper.toResponseDto(existingUser);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<UserEntity> userEntities= this.userRepository.findAll();

        return userEntities
                .stream()
                .map(this.userMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse updateUser(Long id, UpdateUserRequest updateUserRequest) {
        // find the user first
        UserEntity existingUser= this.userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Such user not found with id: %s", id)));

        // update based on the dto fields
        if (updateUserRequest.firstName() != null) {
            existingUser.setFirstName(updateUserRequest.firstName());
        }

        if (updateUserRequest.lastName() != null) {
            existingUser.setLastName(updateUserRequest.lastName());
        }

        if (updateUserRequest.email() != null) {
            existingUser.setEmail(updateUserRequest.email());
        }

        UserEntity updatedUser= this.userRepository.save(existingUser);

        return this.userMapper.toResponseDto(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {
        // find the user first
        UserEntity existingUser= this.userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Such user not found with id: %s", id)));

        this.userRepository.delete(existingUser);
    }
}
