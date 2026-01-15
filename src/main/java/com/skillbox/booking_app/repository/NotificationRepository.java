package com.skillbox.booking_app.repository;

import com.skillbox.booking_app.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
