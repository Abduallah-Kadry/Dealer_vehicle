package com.app.dealer_vehicle.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@NoArgsConstructor
@Data
public class ApiResponse<T> {
    private int status;
    private String message;
    private T data;
    private long timestamp;

    public ApiResponse(HttpStatus status, String message, T data) {
        this.status = status.value();
        this.message = message;
        this.data = data;
        this.timestamp = System.currentTimeMillis();
    }
}
