package ru.busya.booking.mapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import ru.busya.booking.dto.CreateBookingRequestDto;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class BookingRequestMapperTest {

    private BookingRequestMapper bookingRequestMapper;

    @BeforeEach
    void setUp() {
        bookingRequestMapper = new BookingRequestMapperImpl();
    }

    @Test
    void whenMappedToBookingIsSuccessful() {
        var createBookingRequestDto = new CreateBookingRequestDto(1L);
        var bookingMapped = bookingRequestMapper.toBooking(createBookingRequestDto);
        assertEquals(bookingMapped.getUser(), createBookingRequestDto.customerId());
    }

}