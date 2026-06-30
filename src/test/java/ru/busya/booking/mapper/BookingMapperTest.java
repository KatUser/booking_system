package ru.busya.booking.mapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import ru.busya.booking.model.booking.Booking;
import ru.busya.booking.model.booking.BookingStatus;

import static org.assertj.core.api.Assertions.assertThat;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class BookingMapperTest {

    private BookingMapper bookingMapper;

    @BeforeEach
    void setUp() {
        bookingMapper = new BookingMapperImpl();
    }

    @Test
    void whenMappedToBookingDtoSuccessfully() {
        var booking = new Booking(1L, 3L, BookingStatus.NEW);
        var bookingDto = bookingMapper.toBookingDto(booking);
        assertThat(bookingDto.id()).isEqualTo(booking.getId());
        assertThat(bookingDto.userId()).isEqualTo(booking.getUser());
        assertThat(bookingDto.status()).isEqualTo(booking.getBookingStatus().toString());
    }
}