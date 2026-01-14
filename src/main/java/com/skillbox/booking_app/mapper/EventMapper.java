package com.skillbox.booking_app.mapper;

import com.skillbox.booking_app.dto.EventDto;
import com.skillbox.booking_app.entity.Event;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(uses = {LocationMapper.class})
public interface EventMapper {
    EventMapper INSTANCE = Mappers.getMapper(EventMapper.class);

    EventDto toEventDto(Event event);
}
