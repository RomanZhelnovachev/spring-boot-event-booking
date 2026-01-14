package com.skillbox.booking_app.mapper;

import com.skillbox.booking_app.dto.NotificationDto;
import com.skillbox.booking_app.entity.Notification;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface NotificationMapper {
    NotificationMapper INSTANCE = Mappers.getMapper(NotificationMapper.class);

    NotificationDto toNotificationDto(Notification notification);
}
