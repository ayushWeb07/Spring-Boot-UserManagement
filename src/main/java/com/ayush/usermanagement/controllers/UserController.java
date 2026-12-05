package com.ayush.usermanagement.controllers;

import com.ayush.usermanagement.dtos.user.CreateUserRequest;
import com.ayush.usermanagement.dtos.user.UpdateUserRequest;
import com.ayush.usermanagement.dtos.user.UserResponse;
import com.ayush.usermanagement.services.user.IUserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Validated
public class UserController {

    private final IUserService iUserService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody CreateUserRequest createUserRequest) {
        UserResponse user= this.iUserService.createUser(createUserRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(user);
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users= this.iUserService.getAllUsers();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable @Positive(message = "id must be positive value") Long id) {
        UserResponse userById= this.iUserService.getUserById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userById);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable @Positive(message = "id must be positive value") Long id,
            @Valid @RequestBody UpdateUserRequest updateUserRequest
    ) {
        UserResponse updatedUser= this.iUserService.updateUser(id, updateUserRequest);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable @Positive(message = "id must be positive value") Long id) {
        this.iUserService.deleteUser(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Successfully deleted the user");
    }
}
