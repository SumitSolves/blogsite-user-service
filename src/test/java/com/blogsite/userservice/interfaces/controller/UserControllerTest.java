package com.blogsite.userservice.interfaces.controller;

import com.blogsite.userservice.application.dto.UserRegistrationRequest;
import com.blogsite.userservice.application.dto.UserResponse;
import com.blogsite.userservice.domain.model.Role;
import com.blogsite.userservice.domain.model.User;
import com.blogsite.userservice.application.service.UserApplicationService;
import com.blogsite.userservice.domain.model.UserStatus;
import com.blogsite.userservice.interfaces.exception.UserAlreadyExistsException;
import com.blogsite.userservice.security.SecurityConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.test.context.support.WithMockUser;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
@Import(SecurityConfig.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserApplicationService userService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void registerUser_success() throws Exception {

        UserResponse response = new UserResponse();
        response.setId(1L);
        response.setUsername("testuser");
        response.setEmail("testuser@gmail.com");
        response.setRole(Role.USER);
        response.setStatus(UserStatus.ACTIVE);

        when(userService.registerUser(any()))
                .thenReturn(response);

        UserRegistrationRequest request = new UserRegistrationRequest();
        request.setUsername("testuser");
        request.setEmail("testuser@gmail.com");
        request.setPassword("test123");

        mockMvc.perform(post("/api/v1.0/blogsite/user/register")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.username").value("testuser"))
                .andExpect(jsonPath("$.email").value("testuser@gmail.com"))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void registerUser_duplicate_shouldReturnBadRequest() throws Exception {

        when(userService.registerUser(any()))
                .thenThrow(new UserAlreadyExistsException("Username already exists"));

        UserRegistrationRequest request = new UserRegistrationRequest();
        request.setUsername("testuser");
        request.setEmail("testuser@gmail.com");
        request.setPassword("tes123");

        mockMvc.perform(post("/api/v1.0/blogsite/user/register")
                       // .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
               // .andExpect(jsonPath("$.message").value("Username already exists"));
    }

    @Test
    void registerUser_invalidRequest_shouldReturnBadRequest() throws Exception {

        UserRegistrationRequest request = new UserRegistrationRequest();
        request.setUsername("");
        request.setEmail("invalid");
        request.setPassword("123");

        mockMvc.perform(post("/api/v1.0/blogsite/user/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}
