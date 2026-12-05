package com.ayush.usermanagement.controllers;

import com.ayush.usermanagement.dtos.user.CreateUserRequest;
import com.ayush.usermanagement.dtos.user.UserResponse;
import com.ayush.usermanagement.services.user.IUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final IUserService iUserService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody CreateUserRequest createUserRequest) {
        UserResponse user= this.iUserService.createUser(createUserRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(user);
    }

}
