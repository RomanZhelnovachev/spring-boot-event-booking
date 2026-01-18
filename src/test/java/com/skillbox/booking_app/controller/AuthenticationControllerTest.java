package com.skillbox.booking_app.controller;

import com.skillbox.booking_app.dto.AuthResponse;
import com.skillbox.booking_app.dto.LoginRequest;
import com.skillbox.booking_app.dto.RegisterRequest;
import com.skillbox.booking_app.entity.Role;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.security.JwtUtil;
import com.skillbox.booking_app.service.UserService;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.io.IOException;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthenticationControllerTest {

    @Mock
    private AuthenticationManager manager;

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private UserDetailsService service;

    @Mock
    private UserService userService;

    @InjectMocks
    private AuthenticationController controller;

    @Mock
    private HttpServletResponse httpServletResponse;

    @Test
    @DisplayName("When valid data is transmitted, a token is returned")
    void whenCorrectRequest_thenGetCorrectToken()
            throws
            IOException {
        String email = "user@example.com";
        String password = "12345678";
        String token = "token12345678";
        String role = "USER";
        LoginRequest request = new LoginRequest(email,
                password);
        AuthResponse expectedResponse = new AuthResponse(token,
                role);
        User user = new User();
        user.setEmail(email);
        user.setPassword("encodedPassword");
        user.setRole(Role.USER);
        user.setDateCreated(LocalDateTime.now());
        when(manager.authenticate(any())).thenReturn(mock(Authentication.class));
        when(service.loadUserByUsername(email)).thenReturn(user);
        when(jwtUtil.generateToken(user)).thenReturn(token);
        ResponseEntity<AuthResponse> response = controller.login(request,
                httpServletResponse);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).usingRecursiveComparison()
                .isEqualTo(expectedResponse);
        verify(manager).authenticate(any());
        verify(service).loadUserByUsername(email);
        verify(jwtUtil).generateToken(user);
    }

    @Test
    @DisplayName("When invalid credentials are provided, throws exception")
    void whenInvalidCredentials_thenThrowsException() {
        LoginRequest request = new LoginRequest("user@example.com",
                "wrongpass");
        doThrow(new IllegalArgumentException("Invalid email or password")).when(manager)
                .authenticate(any());
        assertThatThrownBy(() -> controller.login(request,
                httpServletResponse))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Invalid email or password");
        verify(manager).authenticate(any());
    }

    @Test
    @DisplayName("When correct request then user registered successfully")
    void whenCorrectRequest_thenCreated() {
        String email = "ivanov@gmail.com";
        String password = "12345678";
        String firstName = "Ivan";
        String lastName = "Ivanov";
        RegisterRequest request = new RegisterRequest(email,
                password,
                firstName,
                lastName);
        User user = new User();
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(Role.USER);
        UserDetails userDetails = user;
        String token = "jwt-token";
        doNothing().when(userService)
                .register(request);
        when(service.loadUserByUsername(email)).thenReturn(userDetails);
        when(jwtUtil.generateToken(userDetails)).thenReturn(token);
        ResponseEntity<AuthResponse> response = controller.register(request,
                httpServletResponse);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()
                .token()).isEqualTo(token);
        assertThat(response.getBody()
                .role()).isEqualTo("USER");
        verify(userService).register(request);
        verify(service).loadUserByUsername(email);
        verify(jwtUtil).generateToken(userDetails);
    }
}