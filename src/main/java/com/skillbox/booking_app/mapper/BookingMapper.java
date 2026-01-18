package com.skillbox.booking_app.mapper;

import com.skillbox.booking_app.dto.BookingDto;
import com.skillbox.booking_app.dto.UserSummaryDto;
import com.skillbox.booking_app.entity.Booking;
import com.skillbox.booking_app.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BookingMapper {
    BookingMapper INSTANCE = Mappers.getMapper(BookingMapper.class);

    default UserSummaryDto toUserSummaryDto(User user) {
        return new UserSummaryDto(user.getId(),
                user.getEmail(),
                user.getRole());
    }

    @Mapping(target = "user", source = "user")
    BookingDto toBookingDto(Booking booking);
}
