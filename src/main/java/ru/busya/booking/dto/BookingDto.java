package ru.busya.booking.dto;

public record BookingDto(
        Long id,
        Long userId,
        String status
) {
}
