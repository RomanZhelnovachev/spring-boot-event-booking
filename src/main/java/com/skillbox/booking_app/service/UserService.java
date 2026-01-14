package com.skillbox.booking_app.service;

import com.skillbox.booking_app.dto.UpdateUserRequest;
import com.skillbox.booking_app.dto.UserInfoDto;
import com.skillbox.booking_app.dto.UserSummaryDto;
import com.skillbox.booking_app.entity.Notification;
import com.skillbox.booking_app.entity.NotificationStatus;
import com.skillbox.booking_app.entity.Role;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.exception.UserNotFoundException;
import com.skillbox.booking_app.mapper.UserMapper;
import com.skillbox.booking_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    @Transactional
    public UserInfoDto addUser(String email,
                               String password,
                               Role role) {
        if (userRepository.existsByEmail(email)) {
            throw new UserNotFoundException(email);
        }
        LocalDateTime now = LocalDateTime.now();
        Notification notification = new Notification();
        notification.setStatus(NotificationStatus.ON);
        notification.setDateCreated(now);
        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPassword(encoder.encode(password));
        newUser.setRole(role);
        newUser.setNotification(notification);
        newUser.setDateCreated(now);
        User userSaved = userRepository.save(newUser);
        log.info("User created with email: {}",
                email);

        return UserMapper.INSTANCE.toInfoDto(userSaved);
    }

    @Transactional(readOnly = true)
    public UserInfoDto findUserById(UUID id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw new UserNotFoundException(id);
        }
        log.info("User found by ID: {}",
                id);
        return UserMapper.INSTANCE.toInfoDto(user.get());
    }

    @Transactional(readOnly = true)
    public List<UserSummaryDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserSummaryDto> result = users.stream()
                .map(UserMapper.INSTANCE::toSummaryDto)
                .toList();
        log.info("Get all users");
        return result;
    }

    @Transactional
    public UserInfoDto updateUser(UUID id,
                                  UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        LocalDateTime now = LocalDateTime.now();
        user.setEmail(request.email());
        Notification notification = user.getNotification();
        if (notification == null) {
            notification = new Notification();
            notification.setId(UUID.randomUUID());
            notification.setDateCreated(now);
            user.setNotification(notification);
        }
        notification.setStatus(request.notificationStatus());
        user.setDateUpdated(now);
        log.info("User successfully updated by ID: {}",
                id);
        userRepository.save(user);
        return UserMapper.INSTANCE.toInfoDto(user);
    }

    @Transactional
    public void deleteUser(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        log.info("User successfully deleted by ID: {}",
                id);
        userRepository.delete(user);
    }
}
