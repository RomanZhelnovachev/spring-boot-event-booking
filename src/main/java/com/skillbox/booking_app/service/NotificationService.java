package com.skillbox.booking_app.service;

import com.skillbox.booking_app.dto.NotificationDto;
import com.skillbox.booking_app.dto.UpdateNotificationRequest;
import com.skillbox.booking_app.entity.Notification;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.exception.UserNotFoundException;
import com.skillbox.booking_app.repository.NotificationRepository;
import com.skillbox.booking_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final NotificationRepository repository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public NotificationDto getNotification(Long userId) {
        Notification notification = getOrCreateNotification(userId);
        log.info("Notification settings for the user have been received: {}",
                userId);
        return new NotificationDto(
                notification.isNotifyNewEvents(),
                notification.isNotifyUpcoming(),
                notification.getNotifyBeforeHours()
        );
    }

    @Transactional
    public void updateNotification(Long userId,
                                   UpdateNotificationRequest request) {
        Notification notification = getOrCreateNotification(userId);
        notification.setNotifyNewEvents(request.notifyNewEvents());
        notification.setNotifyUpcoming(request.notifyUpcoming());
        notification.setNotifyBeforeHours(request.notifyBeforeHours());
        notification.setDateUpdated(LocalDateTime.now());
        repository.save(notification);
        log.info("User notification settings have been updated: {}",
                userId);
    }

    @Transactional
    public void resetNotification(Long userId) {
        Notification notification = getOrCreateNotification(userId);
        notification.setNotifyNewEvents(true);
        notification.setNotifyUpcoming(true);
        notification.setNotifyBeforeHours(24);
        notification.setDateUpdated(LocalDateTime.now());
        repository.save(notification);
        log.info("Notification settings for the user have been reset: {}",
                userId);
    }

    @Transactional
    public String generateTelegramLinkCode(Long userId) {
        String code = UUID.randomUUID()
                .toString()
                .substring(0,
                        8)
                .toUpperCase();
        log.info("A Telegram binding code has been generated for the user: {}",
                userId);
        return code;
    }


    @Transactional
    public void linkTelegramChat(Long userId,
                                 Long chatId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        user.setChatId(chatId);
        userRepository.save(user);
        log.info("Telegram chatId {} is linked to the user: {}",
                chatId,
                userId);
    }

    private Notification getOrCreateNotification(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        if (user.getNotification() == null) {
            Notification notification = new Notification();
            notification.setUser(user);
            notification.setNotifyNewEvents(true);
            notification.setNotifyUpcoming(true);
            notification.setNotifyBeforeHours(24);
            notification.setDateCreated(LocalDateTime.now());
            notification.setDateUpdated(LocalDateTime.now());
            user.setNotification(notification);
            userRepository.save(user);
            log.info("Default notification settings have been created for the user: {}",
                    userId);
        }
        return user.getNotification();
    }
}
