package com.skillbox.booking_app.controller;

import com.skillbox.booking_app.dto.BookingDto;
import com.skillbox.booking_app.dto.EventDto;
import com.skillbox.booking_app.dto.LocationDto;
import com.skillbox.booking_app.dto.UserSummaryDto;
import com.skillbox.booking_app.entity.Role;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.service.BookingService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class BookingControllerTest {

    @Mock
    private BookingService service;

    @InjectMocks
    private BookingController controller;

    @Mock
    private Authentication authentication;

    @Mock
    private User user;

    @Test
    @DisplayName("When user requests bookings then return user's bookings")
    void whenGetBookings_thenReturnUserBookings() {
        Long userId = 1L;
        UserSummaryDto user1 = new UserSummaryDto(1L,
                "ivanov@mail.ru",
                Role.USER);
        UserSummaryDto user2 = new UserSummaryDto(2L,
                "petrov@mail.ru",
                Role.USER);
        LocationDto location = new LocationDto(1L,
                "Moscow");
        EventDto event = new EventDto(1L,
                "Conference",
                "Conference of singers",
                location,
                LocalDateTime.of(2027,
                        10,
                        10,
                        20,
                        30),
                BigDecimal.valueOf(1000L),
                100,
                100);
        BookingDto booking1 = new BookingDto(1L,
                user1,
                true,
                event);
        BookingDto booking2 = new BookingDto(2L,
                user2,
                false,
                event);
        List<BookingDto> expected = List.of(booking1,
                booking2);
        when(authentication.getPrincipal()).thenReturn(user);
        when(user.getId()).thenReturn(userId);
        when(service.getAllBookingsByUserId(userId)).thenReturn(expected);
        List<BookingDto> result = controller.getBookingsByUser(authentication);
        assertThat(result).isEqualTo(expected);
        verify(service).getAllBookingsByUserId(userId);
    }

    @Test
    @DisplayName("When booking canceled then service called")
    void whenCancelBooking_thenServiceCalled() {
        Long bookingId = 2L;
        Long userId = 1L;
        when(authentication.getPrincipal()).thenReturn(user);
        when(user.getId()).thenReturn(userId);
        controller.cancellationOfBooking(authentication,
                bookingId);
        verify(service).deleteBookingByUser(bookingId,
                userId);
    }

    @Test
    @DisplayName("When admin confirms booking then service called")
    void whenAdminConfirmsBooking_thenServiceCalled() {
        Long bookingId = 3L;
        controller.bookingConfirmation(bookingId);
        verify(service).confirmBooking(bookingId);
    }

    @Test
    @DisplayName("When admin deletes booking then service called")
    void whenAdminDeletesBooking_thenServiceCalled() {
        Long bookingId = 4L;
        controller.deleteBooking(bookingId);
        verify(service).deleteBookingByAdmin(bookingId);
    }
}