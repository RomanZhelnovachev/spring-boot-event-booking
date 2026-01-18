package com.skillbox.booking_app.controller;

import com.skillbox.booking_app.dto.NotificationDto;
import com.skillbox.booking_app.dto.TelegramLinkResponse;
import com.skillbox.booking_app.dto.UpdateNotificationRequest;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.exception.UncorrectAuthenticationException;
import com.skillbox.booking_app.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService service;

    @Operation(summary = "Получить настройки уведомлений",
            description = "Возвращает текущие настройки уведомлений пользователя",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Настройки успешно получены"),
                    @ApiResponse(responseCode = "401", description = "Пользователь не авторизован")
            }
    )
    @GetMapping("/user/notifications")
    public ResponseEntity<NotificationDto> getNotification(Authentication authentication) {
        Long userId = getCurrentUserId(authentication);
        NotificationDto preferences = service.getNotification(userId);
        return ResponseEntity.ok(preferences);
    }

    @Operation(summary = "Обновить настройки уведомлений",
            description = "Обновляет настройки уведомлений пользователя",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Настройки успешно обновлены"),
                    @ApiResponse(responseCode = "400", description = "Некорректные данные запроса"),
                    @ApiResponse(responseCode = "401", description = "Пользователь не авторизован")
            }
    )
    @PutMapping("/user/notifications")
    public ResponseEntity<Void> updateNotification(
            Authentication authentication,
            @Valid @RequestBody UpdateNotificationRequest request
    ) {
        try {
            System.out.println(">>> AUTH: " + authentication);
            System.out.println(">>> REQUEST: " + request);

            Long userId = getCurrentUserId(authentication);
            System.out.println(">>> USER ID: " + userId);

            service.updateNotification(userId,
                    request);
            return ResponseEntity.ok()
                    .build();

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Operation(
            summary = "Сбросить настройки уведомлений",
            description = "Сбрасывает настройки уведомлений пользователя к значениям по умолчанию",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Настройки успешно сброшены"),
                    @ApiResponse(responseCode = "401", description = "Пользователь не авторизован")
            }
    )
    @DeleteMapping("/user/notifications")
    public ResponseEntity<Void> resetNotification(Authentication authentication) {
        Long userId = getCurrentUserId(authentication);
        service.resetNotification(userId);
        return ResponseEntity.noContent()
                .build();
    }

    @Operation(
            summary = "Получить код для привязки Telegram",
            description = "Генерирует временный код для привязки Telegram-аккаунта",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Код успешно сгенерирован"),
                    @ApiResponse(responseCode = "401", description = "Пользователь не авторизован"),
                    @ApiResponse(responseCode = "429", description = "Слишком частые запросы (лимит: 1 раз в 5 минут)")
            }
    )
    @PostMapping("/user/telegram/link")
    public ResponseEntity<TelegramLinkResponse> generateTelegramLink(Authentication authentication) {
        Long userId = getCurrentUserId(authentication);
        String code = service.generateTelegramLinkCode(userId);
        return ResponseEntity.ok(new TelegramLinkResponse(code));
    }

    private static Long getCurrentUserId(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UncorrectAuthenticationException("Authentication is not correct");
        }
        User user = (User) authentication.getPrincipal();
        assert user != null;
        return user.getId();
    }
}
