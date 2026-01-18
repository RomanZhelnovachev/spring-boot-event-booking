package com.skillbox.booking_app.service;

import com.skillbox.booking_app.dto.BookingDto;
import com.skillbox.booking_app.dto.CreateBookingRequest;
import com.skillbox.booking_app.dto.PageableBookingResponse;
import com.skillbox.booking_app.entity.Booking;
import com.skillbox.booking_app.entity.Event;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.exception.*;
import com.skillbox.booking_app.mapper.BookingMapper;
import com.skillbox.booking_app.repository.BookingRepository;
import com.skillbox.booking_app.repository.EventRepository;
import com.skillbox.booking_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    @Transactional
    public BookingDto createBooking(Long userId,
                                    CreateBookingRequest request) {
        Booking booking = new Booking();
        Long eventId = request.eventId();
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
        if (event.getAvailableTickets() < request.ticketCount()) {
            throw new EventIsFullyBookedException(eventId);
        }
        booking.setUser(user);
        booking.setEvent(event);
        booking.setConfirmed(false);
        booking.setTicketCount(request.ticketCount());
        booking.setDateCreated(LocalDateTime.now());
        event.setAvailableTickets(event.getAvailableTickets() - request.ticketCount());
        log.info("Booking created: user={}, event={}",
                userId,
                eventId);
        Booking savedBooking = bookingRepository.save(booking);

        return BookingMapper.INSTANCE.toBookingDto(savedBooking);
    }

    @Transactional(readOnly = true)
    public BookingDto findById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId));
        log.info("Booking found with ID: {}",
                bookingId);
        return BookingMapper.INSTANCE.toBookingDto(booking);
    }

    @Transactional(readOnly = true)
    public PageableBookingResponse getAllBookings(Pageable pageable) {
        Page<Booking> page = bookingRepository.findAll(pageable);
        List<BookingDto> content = page.getContent()
                .stream()
                .map(BookingMapper.INSTANCE::toBookingDto)
                .toList();

        return new PageableBookingResponse(
                content,
                page.getTotalElements(),
                page.getTotalPages(),
                pageable.getPageSize(),
                pageable.getPageNumber(),
                pageable.getPageNumber() == 0,
                !page.hasNext(),
                content.isEmpty()
        );
    }

    @Transactional(readOnly = true)
    public List<BookingDto> getAllBookingsByUserId(Long currentUserId) {
        if (userRepository.findById(currentUserId)
                .isEmpty()) {
            throw new UserNotFoundException(currentUserId);
        }
        log.info("Get all bookings by user with ID: {}",
                currentUserId);
        return bookingRepository.findByUserId(currentUserId)
                .stream()
                .map(BookingMapper.INSTANCE::toBookingDto)
                .toList();
    }

    @Transactional
    public void confirmBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId));
        booking.setConfirmed(true);
        booking.setDateUpdated(LocalDateTime.now());
        log.info("Booking successfully confirmed by ID: {}",
                bookingId);
        bookingRepository.save(booking);
    }

    @Transactional
    public void deleteBookingByUser(Long bookingId,
                                    Long currentUserId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId));
        if (!booking.getUser()
                .getId()
                .equals(currentUserId)) {
            throw new AccessDeniedException("Cannot delete another user's booking");
        }
        Event event = booking.getEvent();
        event.setAvailableTickets(event.getAvailableTickets() + booking.getTicketCount());

        log.info("Booking successfully deleted by ID: {}",
                bookingId);
        bookingRepository.delete(booking);
    }

    @Transactional
    public void deleteBookingByAdmin(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId));
        Event event = booking.getEvent();
        event.setAvailableTickets(event.getAvailableTickets() + booking.getTicketCount());

        log.info("Booking successfully deleted by ID: {}",
                bookingId);
        bookingRepository.delete(booking);
    }
}
