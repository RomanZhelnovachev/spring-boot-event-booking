package com.skillbox.booking_app.repository;

import com.skillbox.booking_app.entity.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsByUserIdAndEventId(Long userId,
                                     Long eventId);

    List<Booking> findByUserId(Long userId);

    Page<Booking> findAll(Pageable pageable);
}
