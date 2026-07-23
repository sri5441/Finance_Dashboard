package com.example.finance_dashboard.controllers;

import com.example.finance_dashboard.Entity.User;
import com.example.finance_dashboard.Services.UserService;
import com.example.finance_dashboard.dtos.request.User.UpdateUserRoleRequestDto;
import com.example.finance_dashboard.dtos.request.User.UpdateUserStatusRequestDto;
import com.example.finance_dashboard.dtos.response.User.DeleteUserResponseDto;
import com.example.finance_dashboard.dtos.response.User.UserResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<UserResponseDto> createUser(
            @Valid @RequestBody User requestDto) {
        UserResponseDto requestCreated = userService.createUser(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(requestCreated);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        List<UserResponseDto> usersList = userService.getAllUsers();
        return ResponseEntity.ok(usersList);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        UserResponseDto userResponseDto = userService.getUserById(id);
        return ResponseEntity.ok(userResponseDto);
    }

    @PatchMapping("/{id}/role")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<UserResponseDto> updateUserRole(
            @RequestBody UpdateUserRoleRequestDto roleRequestDto,
            @PathVariable Long id) {
        UserResponseDto userResponseDto = userService.updateUserRole(roleRequestDto, id);
        return ResponseEntity.ok(userResponseDto);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<UserResponseDto> updateUserStatus(
            @RequestBody UpdateUserStatusRequestDto updateStatus,
            @PathVariable Long id) {
        UserResponseDto userResponseDto = userService.updateUserStatus(updateStatus, id);
        return ResponseEntity.ok(userResponseDto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<DeleteUserResponseDto> deleteUser(@PathVariable Long id) {
        DeleteUserResponseDto deleteUserResponseDto = userService.deleteUser(id);
        return ResponseEntity.ok(deleteUserResponseDto);
    }
}