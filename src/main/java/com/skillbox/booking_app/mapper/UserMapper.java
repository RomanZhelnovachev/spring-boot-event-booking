package com.skillbox.booking_app.mapper;

import com.skillbox.booking_app.dto.UserInfoDto;
import com.skillbox.booking_app.dto.UserSummaryDto;
import com.skillbox.booking_app.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(uses = {BookingMapper.class,
        NotificationMapper.class})
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserSummaryDto toSummaryDto(User user);

    UserInfoDto toInfoDto(User user);


}
