package com.skillbox.booking_app.service;

import com.skillbox.booking_app.dto.CreateEventRequest;
import com.skillbox.booking_app.dto.EventDto;
import com.skillbox.booking_app.dto.UpdateEventRequest;
import com.skillbox.booking_app.entity.BookingStatus;
import com.skillbox.booking_app.entity.Event;
import com.skillbox.booking_app.entity.Location;
import com.skillbox.booking_app.exception.EventNotFoundException;
import com.skillbox.booking_app.exception.LocationNotFoundException;
import com.skillbox.booking_app.mapper.EventMapper;
import com.skillbox.booking_app.repository.BookingRepository;
import com.skillbox.booking_app.repository.EventRepository;
import com.skillbox.booking_app.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventService {

    private final EventRepository eventRepository;
    private final LocationRepository locationRepository;
    private final BookingRepository bookingRepository;

    @Transactional
    public EventDto createEvent(CreateEventRequest request){
        Event event = new Event();
        UUID locationId = request.locationId();
        Location location = locationRepository.findById(locationId).orElseThrow(() -> new LocationNotFoundException(locationId));
        event.setName(request.name());
        event.setDescription(request.description());
        event.setLocation(location);
        event.setDateEvent(request.dateEvent());
        event.setPrice(request.price());
        event.setTotalSeats(request.totalSeats());
        event.setAvailableSeats(request.totalSeats());
        event.setDateCreated(LocalDateTime.now());
        log.info("Event successfully created");
        Event savedEvent = eventRepository.save(event);

        return EventMapper.INSTANCE.toEventDto(savedEvent);
    }

    @Transactional(readOnly = true)
    public EventDto findEventById(UUID eventId){
        Event event = eventRepository.findById(eventId).orElseThrow(() -> new EventNotFoundException(eventId));
        log.info("Event found with ID: {}",
                eventId);
        return EventMapper.INSTANCE.toEventDto(event);
    }

    @Transactional(readOnly = true)
    public List<EventDto> getAllEvents(){
        List<Event> events = eventRepository.findAll();
        log.info("Get all events");
        return events.stream()
                .map(EventMapper.INSTANCE::toEventDto)
                .toList();
    }

    @Transactional
    public EventDto updateEvent(UUID eventId, UpdateEventRequest request){
Event event = eventRepository.findById(eventId).orElseThrow(() -> new EventNotFoundException(eventId));
event.setName(request.name());
event.setDescription(request.description());
LocalDateTime eventTime = request.dateEvent();
if(eventTime.isBefore(LocalDateTime.now())){
    throw new IllegalArgumentException("Event date cannot be in the past");
}
event.setDateEvent(eventTime);
event.setPrice(request.price());
event.setDateUpdated(LocalDateTime.now());
log.info("Event with ID: {} successfully updated", eventId);
eventRepository.save(event);

return EventMapper.INSTANCE.toEventDto(event);
    }

    @Transactional
    public void deleteEvent(UUID eventId){
Event event = eventRepository.findById(eventId).orElseThrow(() -> new EventNotFoundException(eventId));
        boolean hasActiveBookings = bookingRepository.existsByEventIdAndStatusNot(eventId, BookingStatus.CANCELLED);
        if (hasActiveBookings) {
            throw new IllegalStateException("Cannot delete event with active bookings");
        }
log.info("Event with ID: {} successfully deleted", eventId);
eventRepository.delete(event);
    }
}
