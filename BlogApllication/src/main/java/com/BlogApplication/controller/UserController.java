package com.BlogApplication.controller;

import com.BlogApplication.DTO.UserDto;
import com.BlogApplication.entities.Users;
import com.BlogApplication.payload.ResponseBuilder;
import com.BlogApplication.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins="*", allowedHeaders="*")
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CREATE USER
    @PostMapping("/create")
    public ResponseEntity<?> createUser(@Valid @RequestBody UserDto userDto) {
        try {
            Users createdUser = userService.createUser(userDto);
            return ResponseBuilder.success(
                    createdUser,
                    "User created successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while creating user: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // GET ALL USERS
    @GetMapping("/all")
    public ResponseEntity<?> getAllUsers() {
        try {
            return ResponseBuilder.success(
                    userService.getAllUsers(),
                    "Users retrieved successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while retrieving users: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // GET USER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Integer id) {
        try {
            Users user = userService.getUserById(id);
            if (user == null) {
                return ResponseBuilder.error(
                        "User not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    user,
                    "User retrieved successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while retrieving user: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // UPDATE USER
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @Valid @RequestBody UserDto userDto) {
        try {
            Users updatedUser = userService.updateUser(userDto, id);
            if (updatedUser == null) {
                return ResponseBuilder.error(
                        "User not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    updatedUser,
                    "User updated successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while updating user: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // DELETE USER
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        try {
            boolean deleted = userService.deleteUser(id);
            if (!deleted) {
                return ResponseBuilder.error(
                        "User not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    null,
                    "User deleted successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while deleting user: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
