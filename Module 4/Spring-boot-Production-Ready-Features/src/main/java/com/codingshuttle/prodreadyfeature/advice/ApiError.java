package com.codingshuttle.prodreadyfeature.advice;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class ApiError {
    private LocalDateTime time;
    private HttpStatus statusCode;
    private String errorMessage;

    public ApiError() {
        this.time = LocalDateTime.now();
    }

    public ApiError(String errorMessage, HttpStatus statusCode) {
        this();
        this.errorMessage = errorMessage;
        this.statusCode = statusCode;
    }
}
