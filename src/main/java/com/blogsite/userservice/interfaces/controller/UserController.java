package com.blogsite.userservice.interfaces.controller;

import com.blogsite.userservice.application.dto.LoginRequest;
import com.blogsite.userservice.application.dto.LoginResponse;
import com.blogsite.userservice.application.dto.UserRegistrationRequest;
import com.blogsite.userservice.application.dto.UserResponse;
import com.blogsite.userservice.application.service.UserApplicationService;
import com.blogsite.userservice.domain.model.User;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1.0/blogsite/user")
public class UserController {

    private final UserApplicationService userApplicationService;

    public UserController(UserApplicationService userApplicationService) {
        this.userApplicationService = userApplicationService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(
           @Valid @RequestBody UserRegistrationRequest request) {

        UserResponse createdUser = userApplicationService.registerUser(request);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        return ResponseEntity.ok(
                userApplicationService.login(request)
        );
    }



}
