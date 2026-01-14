package com.skillbox.booking_app.service;

import com.skillbox.booking_app.dto.BookingDto;
import com.skillbox.booking_app.dto.CreateBookingRequest;
import com.skillbox.booking_app.dto.UpdateBookingRequest;
import com.skillbox.booking_app.entity.Booking;
import com.skillbox.booking_app.entity.BookingStatus;
import com.skillbox.booking_app.entity.Event;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.exception.*;
import com.skillbox.booking_app.mapper.BookingMapper;
import com.skillbox.booking_app.repository.BookingRepository;
import com.skillbox.booking_app.repository.EventRepository;
import com.skillbox.booking_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    @Transactional
    public BookingDto createBooking(UUID userId,
                                    CreateBookingRequest request) {
        Booking booking = new Booking();
        UUID eventId = request.eventId();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new EventNotFoundException(eventId));
        if (bookingRepository.existsByUserIdAndEventId(userId,
                eventId)) {
            throw new BookingAlreadyExistsException(userId,
                    eventId);
        }
        if (event.getDateEvent()
                .isBefore(LocalDateTime.now())) {
            throw new EventAlreadyStartedException(eventId);
        }
        if (event.getAvailableSeats() <= 0) {
            throw new EventIsFullyBookedException(eventId);
        }
        booking.setUser(user);
        booking.setEvent(event);
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setDateCreated(LocalDateTime.now());
        event.setAvailableSeats(event.getAvailableSeats() - 1);
        log.info("Booking created: user={}, event={}",
                userId,
                eventId);
        Booking savedBooking = bookingRepository.save(booking);

        return BookingMapper.INSTANCE.toBookingDto(savedBooking);
    }

    @Transactional(readOnly = true)
    public BookingDto findById(UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId));
        log.info("Booking found with ID: {}",
                bookingId);
        return BookingMapper.INSTANCE.toBookingDto(booking);
    }

    @Transactional(readOnly = true)
    public List<BookingDto> getAllBooking() {
        List<Booking> bookings = bookingRepository.findAll();
        log.info("Get all bookings");
        return bookings.stream()
                .map(BookingMapper.INSTANCE::toBookingDto)
                .toList();
    }

    @Transactional
    public BookingDto updateBooking(UUID bookingId,
                                    UUID currentUserId,
                                    UpdateBookingRequest request) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId));
        if (!booking.getUser()
                .getId()
                .equals(currentUserId)) {
            throw new AccessDeniedException("Cannot update another user's booking");
        }
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new IllegalStateException("Booking is already cancelled");
        }
        BookingStatus status = request.status();
        if (status != BookingStatus.CANCELLED) {
            throw new IllegalArgumentException("Only CANCELLED status is allowed for users");
        }
        Event event = booking.getEvent();
        event.setAvailableSeats(event.getAvailableSeats() + 1);
        booking.setStatus(status);
        booking.setDateUpdated(LocalDateTime.now());
        log.info("Booking successfully updated by ID: {}",
                bookingId);
        bookingRepository.save(booking);
        return BookingMapper.INSTANCE.toBookingDto(booking);
    }

    @Transactional
    public void deleteBooking(UUID bookingId, UUID currentUserId){
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId));
        if(!booking.getUser().getId().equals(currentUserId)){
            throw new AccessDeniedException("Cannot delete another user's booking");
        }
        if(booking.getStatus() != BookingStatus.CANCELLED){
            Event event = booking.getEvent();
            event.setAvailableSeats(event.getAvailableSeats() + 1);
        }
        log.info("Booking successfully deleted by ID: {}",
                bookingId);
        bookingRepository.delete(booking);
    }
}
