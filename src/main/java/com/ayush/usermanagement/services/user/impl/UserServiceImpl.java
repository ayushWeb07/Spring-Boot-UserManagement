package com.ayush.usermanagement.services.user.impl;

import com.ayush.usermanagement.dtos.user.CreateUserRequest;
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
}
