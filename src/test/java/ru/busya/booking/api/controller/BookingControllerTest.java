package ru.busya.booking.api.controller;


import org.junit.jupiter.api.BeforeAll;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpStatus;

import ru.busya.booking.dto.CreateBookingRequestDto;
import ru.busya.booking.dto.CreateBookingResponseDto;
import ru.busya.booking.exception.BookingNotFoundException;
import ru.busya.booking.mapper.BookingMapper;
import ru.busya.booking.mapper.BookingRequestMapper;
import ru.busya.booking.mapper.BookingResponseMapper;
import ru.busya.booking.model.booking.Booking;

import ru.busya.booking.model.booking.BookingStatus;
import ru.busya.booking.service.BookingService;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class BookingControllerTest {

    private BookingController bookingController;

    @Mock
    private CreateBookingRequestDto createBookingRequestDto = mock(CreateBookingRequestDto.class);

    @Mock
    private CreateBookingResponseDto createBookingResponseDto = mock(CreateBookingResponseDto.class);

    @InjectMocks
    private BookingService bookingService = mock(BookingService.class);

    @Mock
    private Booking booking = mock(Booking.class);

    @Spy
    private BookingRequestMapper bookingRequestMapper = mock(BookingRequestMapper.class);

    @Spy
    private BookingResponseMapper bookingResponseMapper = mock(BookingResponseMapper.class);

    @Spy
    private BookingMapper bookingMapper = mock(BookingMapper.class);


    @BeforeAll
    void setUp() {
        bookingController = new BookingController(
                bookingService, bookingRequestMapper, bookingResponseMapper, bookingMapper
        );
    }

    @Test
    void whenCreateBookingIsSuccessFul() {
        doReturn(booking).when(bookingRequestMapper).toBooking(createBookingRequestDto);
        doReturn(createBookingResponseDto).when(bookingResponseMapper).toBookingResponseDto(booking);
        when(bookingService.getBookingById(anyLong())).thenReturn(Optional.of(booking));
        when(bookingService.createBooking(booking)).thenReturn(Optional.of(booking));

        assertEquals(HttpStatus.CREATED,
                bookingController.createBooking(createBookingRequestDto).getStatusCode());
    }

    @Test
    void whenCreateBookingFails() {
        doReturn(booking).when(bookingRequestMapper).toBooking(createBookingRequestDto);
        doReturn(createBookingResponseDto).when(bookingResponseMapper).toBookingResponseDto(booking);
        when(bookingService.getBookingById(anyLong())).thenReturn(Optional.of(booking));
        when(bookingService.createBooking(booking)).thenReturn(Optional.empty());
        assertEquals(HttpStatus.BAD_REQUEST,
                bookingController.createBooking(createBookingRequestDto).getStatusCode());
    }

    @Test
    void whenGetBookingByIdIsSuccessful() {
        when(bookingService.getBookingById(anyLong())).thenReturn(Optional.of(booking));
        assertEquals(HttpStatus.OK,
                bookingController.getBookingById(booking.getId()).getStatusCode());
    }

    @Test
    void whenDeactivateBookingByIdIsSuccessful() {
        when(bookingService.deactivateBookingById(anyLong())).thenReturn(true);
        assertEquals(HttpStatus.OK,
                bookingController.deactivateBookingById(booking.getId()).getStatusCode());
    }

    @Test
    void whenDeactivateBookingContainsNecessaryBody() {
        when(bookingService.deactivateBookingById(anyLong())).thenReturn(true);
        assertTrue(
                bookingController.deactivateBookingById(booking.getId())
                        .toString().contains(
                        "Deactivated booking"
                ));
    }

    @Test
    void whenGetBookingByIdFails() {
        when(bookingService.getBookingById(anyLong())).thenReturn(Optional.empty());
        assertThrows(BookingNotFoundException.class,
                () -> bookingController.getBookingById(5L));
    }


    @Test
    void whenFailedDeactivateBookingContainsNecessaryBody() {
        when(bookingService.deactivateBookingById(anyLong())).thenReturn(false);
        assertThrows(BookingNotFoundException.class,
                () -> bookingController.deactivateBookingById(5L));
    }

    @Test
    void whenReceiveAllBooking() {
        var listOfBookings = List.of(
                booking, new Booking(3L, 5L, BookingStatus.DEACTIVATED),
                new Booking(5L, 2L, BookingStatus.CONFIRMED)
        );
        when(bookingService.getAllBookings()).thenReturn(listOfBookings);

        assertThat(bookingController.getAllBookings().getBody())
                .as("Response body shall not be empty")
                .isNotNull()
                .hasSize(listOfBookings.size());
    }



}