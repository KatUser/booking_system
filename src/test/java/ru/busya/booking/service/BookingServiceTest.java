package ru.busya.booking.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.test.context.ActiveProfiles;
import ru.busya.booking.model.booking.Booking;
import ru.busya.booking.repository.BookingRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ActiveProfiles("test")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private Booking booking = mock(Booking.class);

    @Mock
    private BookingRepository bookingRepository = mock(BookingRepository.class);

    private BookingService bookingService;

    @BeforeEach
    void setUp() {
        bookingService = new BookingService(bookingRepository);
    }

    @Test
    void whenCreateBookingIsSuccessful() {
        when(bookingRepository.save(booking)).thenReturn(booking);
        assertEquals(booking, bookingRepository.save(booking));
    }

    @Test
    void whenGetBookingByIdIsSuccessful() {
        when(bookingRepository.findById(anyLong())).thenReturn(Optional.ofNullable(booking));
        booking.setId(3L);
        var foundBooking = bookingRepository.findById(booking.getId()).get();
        assertEquals(booking, foundBooking);
    }

    @Test
    void whenCancelBookingByIdIsSuccessful() {
        when(bookingRepository.deactivateBookingById(anyLong())).thenReturn(1);
        booking.setId(3L);
        assertTrue(bookingService.deactivateBookingById(booking.getId()));
    }

    @Test
    void whenCreateBookingFails() {
        when(bookingRepository.save(booking)).thenReturn(null);
        assertNull(bookingRepository.save(booking));
    }

    @Test
    void whenGetBookingByIdFails() {
        when(bookingRepository.findById(anyLong())).thenReturn(Optional.empty());
        booking.setId(3L);
        var foundBooking = bookingRepository.findById(booking.getId());
        assertTrue(foundBooking.isEmpty());
    }

    @Test
    void whenCancelBookingByIdFails() {
        when(bookingRepository.deactivateBookingById(anyLong())).thenReturn(0);
        booking.setId(3L);
        assertFalse(bookingService.deactivateBookingById(booking.getId()));
    }

}