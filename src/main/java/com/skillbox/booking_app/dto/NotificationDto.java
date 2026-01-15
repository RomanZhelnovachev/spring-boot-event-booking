package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.NotificationStatus;


public record NotificationDto(Long id, NotificationStatus status) {
}
