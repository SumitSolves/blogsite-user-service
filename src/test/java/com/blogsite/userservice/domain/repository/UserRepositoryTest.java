package com.blogsite.userservice.domain.repository;

import com.blogsite.userservice.domain.model.Role;
import com.blogsite.userservice.domain.model.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest

class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    private User createUser() {
        User user = new User();
        user.setUsername("newuser");
        user.setEmail("newuser@gmail.com");
        user.setPassword("password123");
        user.setRole(Role.USER);
        return user;
    }

    @Test
    @DisplayName("Should save user successfully")
    void shouldSaveUser() {
        User savedUser = userRepository.save(createUser());

        assertThat(savedUser.getId()).isNotNull();
        assertThat(savedUser.getUsername()).isEqualTo("newuser");
    }

    @Test
    @DisplayName("Should find user by username")
    void shouldFindByUsername() {
        userRepository.save(createUser());

        Optional<User> user = userRepository.findByUsername("newuser");

        assertThat(user).isPresent();
        assertThat(user.get().getEmail()).isEqualTo("newuser@gmail.com");
    }

    @Test
    @DisplayName("Should find user by email")
    void shouldFindByEmail() {
        userRepository.save(createUser());

        Optional<User> user = userRepository.findByEmail("newuser@gmail.com");

        assertThat(user).isPresent();
        assertThat(user.get().getUsername()).isEqualTo("newuser");
    }

    @Test
    @DisplayName("Should return empty when username not found")
    void shouldReturnEmptyWhenUsernameNotFound() {
        Optional<User> user = userRepository.findByUsername("unknown");

        assertThat(user).isEmpty();
    }

    @Test
    @DisplayName("Should check existence by username")
    void shouldCheckExistsByUsername() {
        userRepository.save(createUser());

        boolean exists = userRepository.existsByUsername("newuser");

        assertThat(exists).isTrue();
    }

    @Test
    @DisplayName("Should check existence by email")
    void shouldCheckExistsByEmail() {
        userRepository.save(createUser());

        boolean exists = userRepository.existsByEmail("newuser@gmail.com");

        assertThat(exists).isTrue();
    }

    @Test
    @DisplayName("Should delete user successfully")
    void shouldDeleteUser() {
        User savedUser = userRepository.save(createUser());

        userRepository.deleteById(savedUser.getId());

        Optional<User> deleted = userRepository.findById(savedUser.getId());
        assertThat(deleted).isEmpty();
    }
}
