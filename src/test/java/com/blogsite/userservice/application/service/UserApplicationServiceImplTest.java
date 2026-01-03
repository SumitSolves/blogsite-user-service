package com.blogsite.userservice.application.service;

import com.blogsite.userservice.application.dto.UserRegistrationRequest;
import com.blogsite.userservice.application.dto.UserResponse;
import com.blogsite.userservice.domain.model.Role;
import com.blogsite.userservice.domain.model.User;
import com.blogsite.userservice.domain.repository.UserRepository;
import com.blogsite.userservice.interfaces.exception.UserAlreadyExistsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserApplicationServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserApplicationServiceImpl userService;

    private UserRegistrationRequest request;

    @BeforeEach
    void setUp() {
        request = new UserRegistrationRequest();
        request.setUsername("sumit");
        request.setEmail("sumit@gmail.com");
        request.setPassword("test123");
    }

    @Test
    void registerUser_success() {
        // given
        when(userRepository.existsByUsername("sumit")).thenReturn(false);
        when(userRepository.existsByEmail("sumit@gmail.com")).thenReturn(false);

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // when
        UserResponse user = userService.registerUser(request);

        // then
        assertNotNull(user);
        assertEquals("sumit", user.getUsername());
        assertEquals("sumit@gmail.com", user.getEmail());
        assertEquals(Role.USER, user.getRole());

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void registerUser_duplicateUsername_shouldThrowException() {
        // given
        when(userRepository.existsByUsername("sumit")).thenReturn(true);

        // when + then
        UserAlreadyExistsException ex = assertThrows(
                UserAlreadyExistsException.class,
                () -> userService.registerUser(request)
        );

        assertEquals("Username already exists", ex.getMessage());
        verify(userRepository, never()).save(any());
    }

    @Test
    void registerUser_duplicateEmail_shouldThrowException() {
        // given
        when(userRepository.existsByUsername("sumit")).thenReturn(false);
        when(userRepository.existsByEmail("sumit@gmail.com")).thenReturn(true);

        // when + then
        UserAlreadyExistsException ex = assertThrows(
                UserAlreadyExistsException.class,
                () -> userService.registerUser(request)
        );

        assertEquals("Email already exists", ex.getMessage());
        verify(userRepository, never()).save(any());
    }
}
