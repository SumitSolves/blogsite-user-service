package com.blogsite.userservice.application.service;

import com.blogsite.userservice.application.dto.LoginRequest;
import com.blogsite.userservice.application.dto.LoginResponse;
import com.blogsite.userservice.application.dto.UserResponse;
import com.blogsite.userservice.domain.model.User;
import com.blogsite.userservice.application.dto.UserRegistrationRequest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface UserApplicationService {

    UserResponse registerUser(UserRegistrationRequest request);

    LoginResponse login(LoginRequest request);

}
