package com.Narwhals.TODO.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Narwhals.TODO.dto.user.UserDto;
import com.Narwhals.TODO.dto.user.UserResponseDto;
import com.Narwhals.TODO.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;



/**
* This class is a REST controller for managing users in the TODO application. It provides endpoints for user-related operations such as 
* registration, login, logout, and token refresh. The controller interacts with the UserService to perform these operations and returns 
* appropriate responses to the client.
* 
* Please see the {@link com.Narwhals.TODO.controller.UserController} class for true identity
* @author polarbear
*/
@Tag(name = "User Management", description = "Endpoints for managing users in the TODO application")
@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    @Operation(summary = "Get All Users", description = "Endpoint for retrieving all users in the TODO application")
    @GetMapping("/all-users")
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @Operation(summary = "Create User", description = "Endpoint for creating a new user in the TODO application")
    @PostMapping("/")
    public ResponseEntity<UserResponseDto> CreateUser(@RequestBody @Valid UserDto userDto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.createUser(userDto));
    }
    
    @Operation(summary = "Get User by ID", description = "Endpoint for retrieving a user by ID in the TODO application")
    @GetMapping("/")
    public ResponseEntity<UserResponseDto> getUserById(UUID id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @Operation(summary = "Update User", description = "Endpoint for updating an existing user in the TODO application")
    @PatchMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable UUID id, @RequestBody @Valid UserDto userDto) {
        return ResponseEntity.ok(userService.updateUser(id, userDto));
    }

    @Operation(summary = "Delete User", description = "Endpoint for deleting a user by ID in the TODO application")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
