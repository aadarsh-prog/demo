package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
@Transactional
class AuthServiceTest {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;

    @MockBean
    private PasswordEncoder passwordEncoder;


    @Test
    void testRegisterSuccess() {

        User user = new User();
        user.setUsername("john");
        user.setPassword("password123");
         user.setRole("admin");

        when(passwordEncoder.encode("password123")).thenReturn("encoded123");


        String result = authService.register(user);


        assertEquals("successfully registered", result);


        boolean exists = userRepository.existsByUsername("john");
        assertTrue(exists);
    }


    @Test
    void testRegisterDuplicateUser() {

        User existingUser = new User();
        existingUser.setUsername("john");
        existingUser.setPassword("encoded123");
        existingUser.setRole("admin");
        userRepository.save(existingUser);


        User newUser = new User();
        newUser.setUsername("john");
        newUser.setPassword("password123");


        assertThrows(RuntimeException.class, () -> {
            authService.register(newUser);
        });
    }


}