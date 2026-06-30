package ru.busya.booking.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomErrorResponse {
    private String error;       // Тип ошибки (например, "Validation Error")
    private String message;     // Детали (например, "Email не может быть пустым")
    private int status;         // HTTP-статус (например, 400)
    private long timestamp;     // Время возникновения ошибки

    public CustomErrorResponse(String error, String message, int status) {
        this.error = error;
        this.message = message;
        this.status = status;
        this.timestamp = System.currentTimeMillis();
    }
}
