package ru.busya.booking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;
import ru.busya.booking.dto.CreateBookingResponseDto;
import ru.busya.booking.model.booking.Booking;

@Component
@Mapper(componentModel = "spring")
public interface BookingResponseMapper {

    @Mapping(source = "user", target = "customerId")
    @Mapping(source = "bookingStatus", target = "status")
    CreateBookingResponseDto toBookingResponseDto(Booking booking);
}