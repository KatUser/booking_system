package ru.busya.booking.dto;

public record CreateBookingResponseDto(
        Long id,
        Long customerId,
        String status
) {
}
