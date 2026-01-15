package com.skillbox.booking_app.controller;

import com.skillbox.booking_app.dto.AuthResponse;
import com.skillbox.booking_app.dto.LoginRequest;
import com.skillbox.booking_app.dto.RegisterRequest;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.security.JwtUtil;
import com.skillbox.booking_app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationManager manager;
    private final JwtUtil jwtUtil;
    private final UserDetailsService service;
    private final UserService userService;

    @PostMapping("/auth/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        try {
        manager.authenticate(new UsernamePasswordAuthenticationToken(request.email(),
                request.password()));
        } catch (BadCredentialsException e) {
            throw new RuntimeException("Invalid email or password");
        }
        UserDetails userDetails = service.loadUserByUsername(request.email());
        String token = jwtUtil.generateToken(userDetails);
        String role = ((User) userDetails).getRole().name();
        return ResponseEntity.ok(new AuthResponse(token,
                role));
    }

    @PostMapping("/auth/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        userService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }
}
