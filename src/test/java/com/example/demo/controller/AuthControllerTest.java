package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.AuthService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthControllerUnitTest {

    @Mock
    private AuthService authService;

    @InjectMocks
    private AuthController authController;

    @Test
    void register_shouldReturnOk_withMessage() {

        User user = new User(1l,"Alice",  "password123","admin");
        when(authService.register(user)).thenReturn("User registered successfully");


        ResponseEntity<String> response = authController.register(user);


        assertAll(
                () -> assertEquals(HttpStatus.OK, response.getStatusCode()),
                () -> assertEquals("User registered successfully", response.getBody())
        );

    }

    @Test
    void register_shouldThrowException_whenServiceFails() {

        User user = new User(1l,"Alice",  "password123","admin");
        when(authService.register(user)).thenThrow(new RuntimeException("Email already exists"));


        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> authController.register(user)
        );
        assertEquals("Email already exists", ex.getMessage());

    }
}