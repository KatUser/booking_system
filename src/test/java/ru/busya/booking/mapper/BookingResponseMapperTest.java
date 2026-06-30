package ru.busya.booking.mapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import ru.busya.booking.model.booking.Booking;
import ru.busya.booking.model.booking.BookingStatus;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class BookingResponseMapperTest {

    private BookingResponseMapper bookingResponseMapper;

    @BeforeEach
    void setUp() {
        bookingResponseMapper = new BookingResponseMapperImpl();
    }

    @Test
    void whenMappedToBookingResponseDtoSuccessful(){
        var booking = new Booking(2L, 3L, BookingStatus.CONFIRMED);
        var createBookingResponseDto = bookingResponseMapper.toBookingResponseDto(booking);
        assertEquals(booking.getId(), createBookingResponseDto.id());
        assertEquals(booking.getUser(), createBookingResponseDto.customerId());
        assertEquals(booking.getBookingStatus().toString(), createBookingResponseDto.status());
    }
}