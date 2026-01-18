package com.skillbox.booking_app.controller;

import com.skillbox.booking_app.dto.CreateEventRequest;
import com.skillbox.booking_app.dto.EventDto;
import com.skillbox.booking_app.dto.PageableEventResponse;
import com.skillbox.booking_app.dto.UpdateEventRequest;
import com.skillbox.booking_app.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class EventController {

    private final EventService service;

    @Operation(summary = "Получить список мероприятий",
            description = "Позволяет получить постраничный список мероприятий",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Список мероприятий успешно получен")
            })
    @GetMapping("/events")
    public PageableEventResponse events(Pageable pageable) {
        return service.getAllEvents(pageable);
    }

    @Operation(summary = "Получить детали мероприятия",
            description = "Позволяет получить детали мероприятия по ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Мероприятие успешно получено"),
                    @ApiResponse(responseCode = "404", description = "Мероприятие не найдено")
            })
    @GetMapping("/events/{id}")
    public EventDto eventInfo(@PathVariable Long id) {
        return service.findEventById(id);
    }

    @Operation(summary = "Создать мероприятие",
            description = "Позволяет администратору создать мероприятие",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Мероприятие успешно создано"),
                    @ApiResponse(responseCode = "403", description = "Только администраторы могут создать мероприятие")
            })
    @PostMapping("/admin/events")
    public EventDto createEvent(@RequestBody
                                CreateEventRequest request) {
        return service.createEvent(request);
    }

    @Operation(summary = "Обновление мероприятия",
            description = "Позволяет администратору изменить информацию мероприятия",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Мероприятие успешно обновлено"),
                    @ApiResponse(responseCode = "403", description = "Только администраторы могут изменять мероприятие"),
                    @ApiResponse(responseCode = "404", description = "Мероприятие не найдено")
            })
    @PutMapping("/admin/events/{id}")
    public EventDto updateEvent(@PathVariable Long id,
                                @RequestBody
                                UpdateEventRequest request) {
        return service.updateEvent(id,
                request);
    }

    @Operation(summary = "Удаление мероприятия",
            description = "Позволяет администратору удалить мероприятие",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Мероприятие успешно удалено"),
                    @ApiResponse(responseCode = "403", description = "Только администраторы могут удалять мероприятие"),
                    @ApiResponse(responseCode = "404", description = "Мероприятие не найдено")
            })
    @DeleteMapping("/admin/events/{id}")
    public void deleteEvent(@PathVariable Long id) {
        service.deleteEvent(id);
    }
}
