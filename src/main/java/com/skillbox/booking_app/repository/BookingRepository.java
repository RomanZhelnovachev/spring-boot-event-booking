package com.skillbox.booking_app.repository;

import com.skillbox.booking_app.entity.Booking;
import com.skillbox.booking_app.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {
    boolean existsByUserIdAndEventId(UUID userId, UUID eventId);
    boolean existsByEventIdAndStatusNot(UUID eventId, BookingStatus status);
}
