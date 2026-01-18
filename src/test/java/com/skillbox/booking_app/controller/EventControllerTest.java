package com.skillbox.booking_app.controller;

import com.skillbox.booking_app.dto.CreateEventRequest;
import com.skillbox.booking_app.dto.EventDto;
import com.skillbox.booking_app.dto.LocationDto;
import com.skillbox.booking_app.service.EventService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventControllerTest {

    @Mock
    private EventService service;

    @InjectMocks
    private EventController controller;

    @Test
    @DisplayName("When getting event by ID then return event DTO")
    void whenGetEventById_thenReturnEventDto() {
        Long id = 1L;
        EventDto expected = new EventDto(1L,
                "title",
                "desc",
                new LocationDto(1L,
                        "addr"),
                LocalDateTime.now(),
                BigDecimal.TEN,
                10,
                10);
        when(service.findEventById(id)).thenReturn(expected);
        EventDto result = controller.eventInfo(id);
        assertThat(result).isEqualTo(expected);
        verify(service).findEventById(id);
    }

    @Test
    @DisplayName("When creating event then return created event DTO")
    void whenCreateEvent_thenReturnCreatedEventDto() {
        CreateEventRequest request = new CreateEventRequest("title",
                "desc",
                1L,
                LocalDateTime.now(),
                BigDecimal.TEN,
                10);
        EventDto expected = new EventDto(1L,
                "title",
                "desc",
                new LocationDto(1L,
                        "addr"),
                LocalDateTime.now(),
                BigDecimal.TEN,
                10,
                10);
        when(service.createEvent(request)).thenReturn(expected);
        EventDto result = controller.createEvent(request);
        assertThat(result).isEqualTo(expected);
        verify(service).createEvent(request);
    }

    @Test
    @DisplayName("When deleting event then service called")
    void whenDeleteEvent_thenServiceCalled() {
        Long id = 1L;
        controller.deleteEvent(id);
        verify(service).deleteEvent(id);
    }
}