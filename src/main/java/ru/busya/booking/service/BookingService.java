package ru.busya.booking.service;

import lombok.AllArgsConstructor;

import org.springframework.stereotype.Service;

import ru.busya.booking.model.booking.Booking;
import ru.busya.booking.model.booking.BookingStatus;
import ru.busya.booking.repository.BookingRepository;

import java.util.List;
import java.util.Optional;

import java.util.stream.StreamSupport;

@AllArgsConstructor
@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public Optional<Booking> createBooking(Booking booking) {
        booking.setBookingStatus(BookingStatus.NEW);
        return Optional.of(bookingRepository.save(booking));
    }

    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }


    public boolean deactivateBookingById(Long id) {
        return bookingRepository.deactivateBookingById(id) > 0L;
    }

    public List<Booking> getAllBookings() {
        return StreamSupport.stream(
                bookingRepository.findAll().spliterator(), false).
                toList();
    }
}
