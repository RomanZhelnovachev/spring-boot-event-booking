package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.Notification;
import com.skillbox.booking_app.entity.NotificationStatus;

public record UpdateUserRequest(String email, NotificationStatus notificationStatus) {
}
