package com.user_project_task_management.day3.controller;

import com.user_project_task_management.day3.dtos.UpdateUserDTO;
import com.user_project_task_management.day3.dtos.UserRequestDTO;
import com.user_project_task_management.day3.dtos.UserResponseDTO;
import com.user_project_task_management.day3.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/")
    public ResponseEntity<UserResponseDTO>createUser(@Valid @RequestBody UserRequestDTO userRequestDTO)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userRequestDTO));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDTO>createUser(@PathVariable Long userId)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.getUser(userId));
    }

    @GetMapping("/")
    public ResponseEntity<List<UserResponseDTO>>getAllUsers()
    {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
    }

    @PutMapping("/{userId}/")
    public ResponseEntity<UserResponseDTO>updateUser(@PathVariable Long userId, @RequestBody UpdateUserDTO updateUserDTO)
    {
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser(userId,updateUserDTO));
    }

    @DeleteMapping("/{userId}/")
    public ResponseEntity<Void>deleteUser(@PathVariable Long userId)
    {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}
