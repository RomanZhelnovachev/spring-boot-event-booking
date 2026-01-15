package com.skillbox.booking_app.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private static final String ADMIN = "ADMIN";

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http){
http.csrf(AbstractHttpConfigurer::disable)
        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(a -> a
                .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()
                .requestMatchers(HttpMethod.POST, "/auth/register").permitAll()
                .requestMatchers(HttpMethod.GET, "/events").permitAll()
                .requestMatchers(HttpMethod.GET, "/events/{id}").authenticated()
                .requestMatchers(HttpMethod.POST, "/admin/events").hasAuthority(ADMIN)
                .requestMatchers(HttpMethod.PUT, "/admin/events/{id}").hasAuthority(ADMIN)
                .requestMatchers(HttpMethod.DELETE, "/admin/events/{id}").hasAuthority(ADMIN)
                .requestMatchers(HttpMethod.GET, "/bookings").permitAll()
                .requestMatchers(HttpMethod.POST, "/bookings").authenticated()
                .requestMatchers(HttpMethod.DELETE, "/bookings/{id}").authenticated()
                .requestMatchers(HttpMethod.GET, "/admin/bookings").hasAuthority(ADMIN)
                .requestMatchers(HttpMethod.PUT, "/admin/bookings/{id}/confirm").hasAuthority(ADMIN)
                .requestMatchers(HttpMethod.DELETE, "/admin/bookings/{id}").hasAuthority(ADMIN)
                .requestMatchers(HttpMethod.GET, "/user/notifications").authenticated()
                .requestMatchers(HttpMethod.PUT, "/user/notifications").authenticated()
                .requestMatchers(HttpMethod.DELETE, "/user/notifications").authenticated()
                .requestMatchers(HttpMethod.POST, "/user/telegram/link").authenticated()
                .anyRequest().authenticated());
return http.build();
    }
}
