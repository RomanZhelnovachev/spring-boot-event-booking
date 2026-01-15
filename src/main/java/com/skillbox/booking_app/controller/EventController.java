package com.skillbox.booking_app.controller;

import com.skillbox.booking_app.dto.CreateEventRequest;
import com.skillbox.booking_app.dto.EventDto;
import com.skillbox.booking_app.dto.PageableEventResponse;
import com.skillbox.booking_app.dto.UpdateEventRequest;
import com.skillbox.booking_app.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class EventController {

    private final EventService service;

    @GetMapping("/events")
    public PageableEventResponse events(Pageable pageable) {
        return service.getAllEvents(pageable);
    }

    @GetMapping("/events/{id}")
    public EventDto eventInfo(@PathVariable Long id) {
        return service.findEventById(id);
    }

    @PostMapping("/admin/events")
    public EventDto createEvent(@RequestBody
                                CreateEventRequest request) {
        return service.createEvent(request);

    }

    @PutMapping("/admin/events/{id}")
    public EventDto updateEvent(@PathVariable Long id,
                                @RequestBody
                                UpdateEventRequest request) {
        return service.updateEvent(id,
                request);
    }

    @DeleteMapping("/admin/events/{id}")
    public void deleteEvent(@PathVariable Long id){
        service.deleteEvent(id);
    }
}
