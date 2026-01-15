package com.skillbox.booking_app.controller;

import com.skillbox.booking_app.dto.NotificationDto;
import com.skillbox.booking_app.dto.TelegramLinkRequest;
import com.skillbox.booking_app.dto.UpdateNotificationRequest;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService service;

    @GetMapping("/user/notifications")
    public NotificationDto notificationSettings(Authentication authentication){
        return service.findNotification(getCurrentUserId(authentication));
    }

    @PutMapping("/user/notifications")
public NotificationDto updatingSettings(Authentication authentication, @RequestBody
                                        UpdateNotificationRequest request){
        return service.updateNotification(getCurrentUserId(authentication), request);
    }

    @DeleteMapping("/user/notifications")
    public void resetSettings(Authentication authentication){
        service.resetNotificationToDefault(getCurrentUserId(authentication));
    }

    @PostMapping("/user/telegram/link")
    public void telegramLinking(Authentication authentication, @RequestBody TelegramLinkRequest request){
        service.linkTelegram(getCurrentUserId(authentication), request);
    }

    private static Long getCurrentUserId(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return user.getId();
    }
}
