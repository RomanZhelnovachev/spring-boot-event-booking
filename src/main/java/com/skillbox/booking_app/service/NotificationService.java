package com.skillbox.booking_app.service;

import com.skillbox.booking_app.dto.NotificationDto;
import com.skillbox.booking_app.dto.TelegramLinkRequest;
import com.skillbox.booking_app.dto.UpdateNotificationRequest;
import com.skillbox.booking_app.entity.Notification;
import com.skillbox.booking_app.entity.NotificationStatus;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.exception.UserNotFoundException;
import com.skillbox.booking_app.mapper.NotificationMapper;
import com.skillbox.booking_app.repository.NotificationRepository;
import com.skillbox.booking_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final NotificationRepository repository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
public NotificationDto findNotification(Long userId){
        Notification notification = getNotificationByUserId(userId);
        log.info("Find notification by userID: {}", userId);
        return NotificationMapper.INSTANCE.toNotificationDto(notification);
    }

    @Transactional
    public NotificationDto updateNotification(Long userId, UpdateNotificationRequest request){
        Notification notification = getNotificationByUserId(userId);
        notification.setStatus(request.status());
        notification.setDateUpdated(LocalDateTime.now());
        log.info("Update notification by userID: {}", userId);
        repository.save(notification);
        return NotificationMapper.INSTANCE.toNotificationDto(notification);
    }

    @Transactional
    public void resetNotificationToDefault(Long userId) {
        Notification notification = getNotificationByUserId(userId);
        notification.setStatus(NotificationStatus.ON);
        notification.setDateUpdated(LocalDateTime.now());
        log.info("Reset notification by userID: {}", userId);
        repository.save(notification);
    }

    @Transactional
    public void linkTelegram(Long userId, TelegramLinkRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        user.setChatId(request.chatId());
        log.info("Link Telegram to user with ID: {}", userId);
        userRepository.save(user);
    }

    private Notification getNotificationByUserId(Long userId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        return user.getNotification();
    }
}
