package ru.busya.booking.repository;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import ru.busya.booking.model.booking.Booking;
import ru.busya.booking.model.booking.BookingStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Transactional
@ActiveProfiles("test")
@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class BookingRepositoryTest {

    @Autowired
    private BookingRepository bookingRepository;

    private Booking booking;

    @BeforeEach
    void setUp() {
        booking = new Booking();
        booking.setUser(1L);
        booking.setBookingStatus(BookingStatus.NEW);
        bookingRepository.save(booking);
    }

    @AfterEach
    void tearDown() {
        bookingRepository.deleteAll();
    }

    @Test
    void whenSaveUserIsSuccessful() {
        var bookingId = booking.getId();
        var res = bookingRepository.findById(bookingId).get();
        assertEquals(booking, res);
    }

    @Test
    void whenCannotSaveBookingWithSameUserId() {
        bookingRepository.save(booking);
        assertEquals(1, bookingRepository.count());
    }

    @Test
    void whenSaveBookingsWithDifferentUserIdsIsSuccessful() {
        bookingRepository.save(new Booking(null, 2L, BookingStatus.NEW));
        assertEquals(2, bookingRepository.count());
    }

    @Test
    void whenDeleteBookingByUserIdIsSuccessful() {
        var userId = booking.getUser();
        bookingRepository.deleteByUser(userId);
        assertEquals(0, bookingRepository.count());
    }

    @Test
    void whenDeleteBookingByIdIsSuccessful() {
        var bookingId = booking.getId();
        bookingRepository.deleteById(bookingId);
        assertEquals(0, bookingRepository.count());
    }

    @Test
    void whenDeleteBookingByIdIsNotSuccessful() {
        bookingRepository.deleteById(6L);
        assertEquals(1, bookingRepository.count());
    }

    @Test
    void whenDeleteBookingByUserIdIsNotSuccessful() {
        bookingRepository.deleteByUser(10L);
        assertEquals(1, bookingRepository.count());
    }
}