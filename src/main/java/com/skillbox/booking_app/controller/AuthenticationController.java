package com.skillbox.booking_app.controller;

import com.skillbox.booking_app.dto.AuthResponse;
import com.skillbox.booking_app.dto.LoginRequest;
import com.skillbox.booking_app.dto.RegisterRequest;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.security.JwtUtil;
import com.skillbox.booking_app.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;


@RestController
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationManager manager;
    private final JwtUtil jwtUtil;
    private final UserDetailsService service;
    private final UserService userService;

    @Operation(summary = "Аутентификация пользователей",
            description = "Выполняет вход пользователя по email и паролю",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Успешная аутентификация"),
                    @ApiResponse(responseCode = "401", description = "Некорректный email или пароль")
            })
    @PostMapping("/auth/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request,
                                              HttpServletResponse response) {
        manager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(),
                        request.password())
        );
        UserDetails userDetails = service.loadUserByUsername(request.email());
        String token = jwtUtil.generateToken(userDetails);
        String role = ((User) userDetails).getRole()
                .name();
        ResponseCookie jwtCookie = ResponseCookie.from("jwt",
                        token)
                .httpOnly(true)
                .secure(false)
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ofDays(1))
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE,
                jwtCookie.toString());
        return ResponseEntity.ok(new AuthResponse(token,
                role));
    }

    @Operation(summary = "Регистрация пользователей",
            description = "Выполняет регистрацию пользователей, создавая пользователя в базе данных. По умолчанию выставляются включённые уведомления, роль - пользователь",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Пользователь успешно зарегистрирован"),
                    @ApiResponse(responseCode = "409", description = "Пользователь с таким email уже зарегистрирован")
            })
    @PostMapping("/auth/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request,
                                                 HttpServletResponse response) {
        userService.register(request);
        UserDetails userDetails = service.loadUserByUsername(request.email());
        String token = jwtUtil.generateToken(userDetails);
        String role = ((User) userDetails).getRole()
                .name();
        ResponseCookie jwtCookie = ResponseCookie.from("jwt",
                        token)
                .httpOnly(true)
                .secure(false)
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ofDays(1))
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE,
                jwtCookie.toString());
        return ResponseEntity.ok(new AuthResponse(token,
                role));
    }
}
