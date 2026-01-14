package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.NotificationStatus;
import com.skillbox.booking_app.entity.User;

import java.util.UUID;

public record NotificationDto(UUID id, NotificationStatus status) {
}
