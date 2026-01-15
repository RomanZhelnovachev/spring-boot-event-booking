package com.skillbox.booking_app.controller;

import com.skillbox.booking_app.dto.BookingDto;
import com.skillbox.booking_app.dto.CreateBookingRequest;
import com.skillbox.booking_app.dto.PageableBookingResponse;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;

    @GetMapping("/bookings")
    public List<BookingDto> getBookingsByUser(Authentication authentication) {
        return service.getAllBookingsByUserId(getCurrentUserId(authentication));
    }

    @PostMapping("/bookings")
    public BookingDto createBooking(Authentication authentication,
                                    @RequestBody
                                    CreateBookingRequest request) {
        return service.createBooking(getCurrentUserId(authentication),
                request);
    }

    @DeleteMapping("/bookings/{id}")
    public void cancellationOfBooking(Authentication authentication,
                                      @PathVariable Long bookingId) {
        service.deleteBookingByUser(bookingId, getCurrentUserId(authentication));
    }

    @GetMapping("/admin/bookings")
    public PageableBookingResponse getAllBookings(Pageable pageable){
        return service.getAllBookings(pageable);
    }

    @PutMapping("/admin/bookings/{id}/confirm")
    public void bookingConfirmation(@PathVariable Long bookingId){
        service.confirmBooking(bookingId);
    }

    @DeleteMapping("/admin/bookings/{id}")
    public void deleteBooking(@PathVariable Long bookingId){
        service.deleteBookingByAdmin(bookingId);
    }

    private static Long getCurrentUserId(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return user.getId();
    }
}
