package ru.busya.booking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;
import ru.busya.booking.dto.BookingDto;
import ru.busya.booking.model.booking.Booking;

@Component
@Mapper(componentModel = "spring")
public interface BookingMapper {

    @Mapping(source = "user", target = "userId")
    @Mapping(source = "bookingStatus", target = "status")
    BookingDto toBookingDto(Booking booking);
}
