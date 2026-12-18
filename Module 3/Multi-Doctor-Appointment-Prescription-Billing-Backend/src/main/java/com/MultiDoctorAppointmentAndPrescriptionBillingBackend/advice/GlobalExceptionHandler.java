package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.advice;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.ApiError;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.ApiResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception.*;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception.Exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFound(ResourceNotFoundException resourceNotFoundException) {
        ApiError handleResourceNotFoundException = ApiError.builder()
                .status(HttpStatus.NOT_FOUND)
                .message(resourceNotFoundException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleResourceNotFoundException), handleResourceNotFoundException.getStatus());
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<?>> handleBadRequestException(BadRequestException badRequestException) {
        ApiError handleBadRequestException = ApiError.builder()
                .status(HttpStatus.BAD_REQUEST)
                .message(badRequestException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleBadRequestException), handleBadRequestException.getStatus());
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiResponse<?>> handleConflictException(ConflictException conflictException) {
        ApiError handlConflictException = ApiError.builder()
                .status(HttpStatus.CONFLICT)
                .message(conflictException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handlConflictException), handlConflictException.getStatus());
    }

    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ApiResponse<?>> handleForbiddenException(ForbiddenException forbiddenException) {
        ApiError handleForbiddenException = ApiError.builder()
                .status(HttpStatus.FORBIDDEN)
                .message(forbiddenException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleForbiddenException), handleForbiddenException.getStatus());
    }

    @ExceptionHandler(InternalServerException.class)
    public ResponseEntity<ApiResponse<?>> handleInternalServerException(InternalServerException internalServerException) {
        ApiError handleInternalServerException = ApiError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .message(internalServerException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleInternalServerException), handleInternalServerException.getStatus());
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<?>> handleUnauthorizedException(UnauthorizedException unauthorizedException) {
        ApiError handleUnauthorizedException = ApiError.builder()
                .status(HttpStatus.UNAUTHORIZED)
                .message(unauthorizedException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleUnauthorizedException), handleUnauthorizedException.getStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleException(Exception exception) {
        ApiError handleException = ApiError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .message(exception.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleException), handleException.getStatus());
    }
}
