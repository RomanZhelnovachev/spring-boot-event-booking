package com.skillbox.booking_app.mapper;

import com.skillbox.booking_app.dto.LocationDto;
import com.skillbox.booking_app.entity.Location;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface LocationMapper {
    LocationMapper INSTANCE = Mappers.getMapper(LocationMapper.class);

    LocationDto toLocationDto(Location location);
}
