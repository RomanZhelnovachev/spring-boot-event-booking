package com.skillbox.booking_app.controller;

import com.skillbox.booking_app.dto.BookingDto;
import com.skillbox.booking_app.dto.CreateBookingRequest;
import com.skillbox.booking_app.dto.PageableBookingResponse;
import com.skillbox.booking_app.entity.User;
import com.skillbox.booking_app.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;

    @Operation(summary = "Мои бронирования",
            description = "Получить пользователем свои бронирования",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Успешно получены бронирования пользователем"),
                    @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован")
            })
    @GetMapping("/bookings")
    public List<BookingDto> getBookingsByUser(Authentication authentication) {
        return service.getAllBookingsByUserId(getCurrentUserId(authentication));
    }

    @Operation(summary = "Создание бронирования",
            description = "Создаёт неподтверждённое бронирование",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Бронирование успешно создано"),
                    @ApiResponse(responseCode = "404", description = "Мероприятие не найдено"),
                    @ApiResponse(responseCode = "409", description = "Бронирование уже существует")
            })
    @PostMapping("/bookings")
    public BookingDto createBooking(Authentication authentication,
                                    @RequestBody
                                    CreateBookingRequest request) {
        return service.createBooking(getCurrentUserId(authentication),
                request);
    }

    @Operation(summary = "Отмена бронирования",
            description = "Отменяет бронирование",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Бронирование успешно отменено"),
                    @ApiResponse(responseCode = "403", description = "Пользователь может отменить только свои бронирования"),
                    @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
            })
    @DeleteMapping("/bookings/{id}")
    public void cancellationOfBooking(Authentication authentication,
                                      @PathVariable Long bookingId) {
        service.deleteBookingByUser(bookingId,
                getCurrentUserId(authentication));
    }

    @Operation(summary = "Получить все бронирования",
            description = "Позволяет администратору получить пагинацию всех бронирований",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Бронирования успешно получены"),
                    @ApiResponse(responseCode = "403", description = "Только администраторы могут получить список всех бронирований")
            })
    @GetMapping("/admin/bookings")
    public PageableBookingResponse getAllBookings(Pageable pageable) {
        return service.getAllBookings(pageable);
    }

    @Operation(summary = "Подтвердить бронирование",
            description = "Позволяет администратору подтвердить бронирование",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Бронирование успешно подтверждено"),
                    @ApiResponse(responseCode = "403", description = "Только администраторы могут подтвердить бронирование"),
                    @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
            })
    @PutMapping("/admin/bookings/{id}/confirm")
    public void bookingConfirmation(@PathVariable Long bookingId) {
        service.confirmBooking(bookingId);
    }

    @Operation(summary = "Удаление бронирования",
            description = "Позволяет администратору удалить бронирование",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Бронирование успешно удалено"),
                    @ApiResponse(responseCode = "403", description = "Только администраторы могут удалить бронирование"),
                    @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
            })
    @DeleteMapping("/admin/bookings/{id}")
    public void deleteBooking(@PathVariable Long bookingId) {
        service.deleteBookingByAdmin(bookingId);
    }

    private static Long getCurrentUserId(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return user.getId();
    }
}
