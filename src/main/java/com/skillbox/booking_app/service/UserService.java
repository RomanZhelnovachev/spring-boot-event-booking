package com.skillbox.booking_app.service;

import com.skillbox.booking_app.dto.RegisterRequest;
import com.skillbox.booking_app.dto.UpdateUserRequest;
import com.skillbox.booking_app.dto.UserInfoDto;
import com.skillbox.booking_app.dto.UserSummaryDto;
import com.skillbox.booking_app.entity.Notification;
import com.skillbox.booking_app.entity.NotificationStatus;
import com.skillbox.booking_app.entity.Role;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.exception.UserAlreadyExistsException;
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


@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;

    @Transactional
    public void register(RegisterRequest request) {
        String email = request.email();
        if (repository.existsByEmail(email)) {
            throw new UserAlreadyExistsException(email);
        }
        LocalDateTime now = LocalDateTime.now();
        Notification notification = new Notification();
        notification.setStatus(NotificationStatus.ON);
        notification.setNotifyNewEvents(true);
        notification.setNotifyUpcoming(true);
        notification.setNotifyBeforeHours(24);
        notification.setDateCreated(now);
        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPassword(encoder.encode(request.password()));
        newUser.setRole(Role.USER);
        newUser.setNotification(notification);
        notification.setUser(newUser);
        newUser.setDateCreated(now);
        log.info("User successfully registered");
        repository.save(newUser);
    }

    @Transactional(readOnly = true)
    public UserInfoDto findUserById(Long id) {
        Optional<User> user = repository.findById(id);
        if (user.isEmpty()) {
            throw new UserNotFoundException(id);
        }
        log.info("User found by ID: {}",
                id);
        return UserMapper.INSTANCE.toInfoDto(user.get());
    }

    @Transactional(readOnly = true)
    public List<UserSummaryDto> getAllUsers() {
        List<User> users = repository.findAll();
        List<UserSummaryDto> result = users.stream()
                .map(UserMapper.INSTANCE::toSummaryDto)
                .toList();
        log.info("Get all users");
        return result;
    }

    @Transactional
    public UserInfoDto updateUser(Long id,
                                  UpdateUserRequest request) {
        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        LocalDateTime now = LocalDateTime.now();
        user.setEmail(request.email());
        Notification notification = user.getNotification();
        if (notification == null) {
            notification = new Notification();
            notification.setDateCreated(now);
            user.setNotification(notification);
        }
        notification.setStatus(request.notificationStatus());
        user.setDateUpdated(now);
        log.info("User successfully updated by ID: {}",
                id);
        repository.save(user);
        return UserMapper.INSTANCE.toInfoDto(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        log.info("User successfully deleted by ID: {}",
                id);
        repository.delete(user);
    }
}
