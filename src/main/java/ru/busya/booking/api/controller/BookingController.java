package ru.busya.booking.api.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import ru.busya.booking.dto.BookingDto;
import ru.busya.booking.dto.CreateBookingRequestDto;
import ru.busya.booking.dto.CreateBookingResponseDto;
import ru.busya.booking.exception.BookingNotFoundException;
import ru.busya.booking.mapper.BookingMapper;
import ru.busya.booking.mapper.BookingRequestMapper;
import ru.busya.booking.mapper.BookingResponseMapper;
import ru.busya.booking.service.BookingService;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/booking")
public class BookingController {

    private final BookingService bookingService;

    private final BookingRequestMapper bookingRequestMapper;

    private final BookingResponseMapper bookingResponseMapper;

    private final BookingMapper bookingMapper;

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE}
    )
    public ResponseEntity<CreateBookingResponseDto> createBooking(
            @Valid @RequestBody CreateBookingRequestDto createBookingRequestDto
    ) {
        var booking = bookingRequestMapper.toBooking(createBookingRequestDto);
        var bookingCreated = bookingService.createBooking(booking);

        return bookingCreated.map(value -> ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingResponseMapper.toBookingResponseDto(value))).orElseGet(()
                -> ResponseEntity.status(HttpStatus.BAD_REQUEST).build());
    }

    @PostMapping("/deactivate/{id}")
    public ResponseEntity<String> deactivateBookingById(@PathVariable Long id) {
        var res = bookingService.deactivateBookingById(id);
        if(res) {
            return ResponseEntity.ok().body(String.format("Deactivated booking with id %d", id));
        }
        throw new BookingNotFoundException(String.format("Booking with id %d not found", id));


    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingDto> getBookingById(@PathVariable Long id) {
        var optionalBookingRequested = bookingService.getBookingById(id);
                return optionalBookingRequested
                .map(booking -> ResponseEntity.ok(bookingMapper.toBookingDto(booking)))
                .orElseThrow(() -> new BookingNotFoundException(String.format("Booking with id %d Not found", id)));

    }

    @GetMapping("/all")
    public ResponseEntity<List<BookingDto>> getAllBookings() {
        var bookings = bookingService.getAllBookings();
        List<BookingDto> bookingDtoList = new ArrayList<>();
        bookings.forEach(booking -> bookingDtoList.add(bookingMapper.toBookingDto(booking)));
        return ResponseEntity.ok().body(bookingDtoList);

    }


}
