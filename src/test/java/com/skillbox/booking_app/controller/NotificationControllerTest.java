package com.skillbox.booking_app.controller;


import com.skillbox.booking_app.dto.NotificationDto;
import com.skillbox.booking_app.dto.TelegramLinkResponse;
import com.skillbox.booking_app.dto.UpdateNotificationRequest;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.service.NotificationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NotificationControllerTest {

    @Mock
    private NotificationService service;

    @InjectMocks
    private NotificationController controller;

    @Mock
    private Authentication authentication;

    @Mock
    private User user;

    @BeforeEach
    void setUp() {
        when(authentication.getPrincipal()).thenReturn(user);
        when(authentication.isAuthenticated()).thenReturn(true);
    }

    @Test
    @DisplayName("When getting notification settings then return preferences")
    void whenGetNotification_thenReturnPreferences() {
        Long userId = 1L;
        NotificationDto expected = new NotificationDto(true,
                true,
                24);
        when(authentication.getPrincipal()).thenReturn(user);
        when(user.getId()).thenReturn(userId);
        when(service.getNotification(userId)).thenReturn(expected);
        ResponseEntity<NotificationDto> result = controller.getNotification(authentication);
        assertThat(result.getBody()).isEqualTo(expected);
        verify(service).getNotification(userId);
    }

    @Test
    @DisplayName("When updating notification settings then service called")
    void whenUpdateNotification_thenServiceCalled() {
        Long userId = 1L;
        UpdateNotificationRequest request = new UpdateNotificationRequest(true,
                false,
                12);
        when(authentication.getPrincipal()).thenReturn(user);
        when(user.getId()).thenReturn(userId);
        controller.updateNotification(authentication,
                request);
        verify(service).updateNotification(userId,
                request);
    }

    @Test
    @DisplayName("When resetting notification settings then service called")
    void whenResetNotification_thenServiceCalled() {
        Long userId = 1L;
        when(authentication.getPrincipal()).thenReturn(user);
        when(user.getId()).thenReturn(userId);
        controller.resetNotification(authentication);
        verify(service).resetNotification(userId);
    }

    @Test
    @DisplayName("When generating Telegram link then return code")
    void whenGenerateTelegramLink_thenReturnCode() {
        Long userId = 1L;
        String code = "ABC123";
        TelegramLinkResponse expected = new TelegramLinkResponse(code);
        when(authentication.getPrincipal()).thenReturn(user);
        when(user.getId()).thenReturn(userId);
        when(service.generateTelegramLinkCode(userId)).thenReturn(code);
        ResponseEntity<TelegramLinkResponse> result = controller.generateTelegramLink(authentication);
        assertThat(result.getBody()).isEqualTo(expected);
        verify(service).generateTelegramLinkCode(userId);
    }
}