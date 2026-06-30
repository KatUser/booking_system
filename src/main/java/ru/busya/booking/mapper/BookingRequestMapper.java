package ru.busya.booking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import org.springframework.stereotype.Component;
import ru.busya.booking.dto.CreateBookingRequestDto;
import ru.busya.booking.model.booking.Booking;


@Component
@Mapper(componentModel = "spring")
public interface BookingRequestMapper {

        @Mapping(source = "customerId", target = "user")
        @Mapping(target = "id", ignore = true)
        @Mapping(target = "bookingStatus", ignore = true)
        Booking toBooking(CreateBookingRequestDto dto);

    }



