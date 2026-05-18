
package com.example.demo.repository;

import com.example.demo.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    private User user;

    @BeforeEach
    void setUp() {
        // Arrange - saved fresh before each test
        user = new User();
        user.setUsername("alice");
        user.setPassword("password123");
        user.setRole("admin");
        userRepository.save(user);
    }

    // ─── findByUsername ────────────────────────────────────────────

    @Test
    @DisplayName("findByUsername - should return user when username exists")
    void findByUsername_shouldReturnUser_whenUsernameExists() {

        Optional<User> result = userRepository.findByUsername("alice");


        assertAll(
                () -> assertTrue(result.isPresent()),
                () -> assertEquals("alice", result.get().getUsername())
        );
    }

    @Test

    void findByUsername_shouldReturnEmpty_whenUsernameNotFound() {

        Optional<User> result = userRepository.findByUsername("ghost");


        assertTrue(result.isEmpty());
    }


    @Test

    void existsByUsername_shouldReturnTrue_whenUsernameExists() {

        boolean exists = userRepository.existsByUsername("alice");


        assertTrue(exists);
    }

    @Test

    void existsByUsername_shouldReturnFalse_whenUsernameNotFound() {

        boolean exists = userRepository.existsByUsername("ghost");


        assertFalse(exists);
    }


    @Test
    @DisplayName("findByUsername - should return empty when searching blank username")
    void findByUsername_shouldReturnEmpty_whenUsernameIsBlank() {

        Optional<User> result = userRepository.findByUsername("");


        assertTrue(result.isEmpty());
    }
}