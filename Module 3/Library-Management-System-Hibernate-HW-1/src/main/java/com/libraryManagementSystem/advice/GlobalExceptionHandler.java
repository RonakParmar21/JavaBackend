package com.libraryManagementSystem.advice;

import com.libraryManagementSystem.dto.common.ApiError;
import com.libraryManagementSystem.dto.common.ApiResponse;
import com.libraryManagementSystem.exception.*;
import com.libraryManagementSystem.exception.Exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFound(ResourceNotFoundException resourceNotFoundException) {
        ApiError handleResourceNotFound = ApiError.builder()
                .status(HttpStatus.NOT_FOUND)
                .message(resourceNotFoundException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleResourceNotFound), handleResourceNotFound.getStatus());
    }

    @ExceptionHandler(InternalServerException.class)
    public ResponseEntity<ApiResponse<?>> handleInternalServerException(InternalServerException internalServerException) {
        ApiError handleInternalServerException = ApiError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .message(internalServerException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleInternalServerException), handleInternalServerException.getStatus());
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<?>> handleBadRequestException(BadRequestException badRequestException) {
        ApiError handleBadRequestException = ApiError.builder()
                .status(HttpStatus.BAD_REQUEST)
                .message(badRequestException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleBadRequestException), handleBadRequestException.getStatus());
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<?>> handleUnauthorizedException(UnauthorizedException unauthorizedException) {
        ApiError handleUnauthorzedException = ApiError.builder()
                .status(HttpStatus.UNAUTHORIZED)
                .message(unauthorizedException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleUnauthorzedException), handleUnauthorzedException.getStatus());
    }

    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ApiResponse<?>> handleForbiddenException(ForbiddenException forbiddenException) {
        ApiError handleForbiddenException = ApiError.builder()
                .status(HttpStatus.FORBIDDEN)
                .message(forbiddenException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleForbiddenException), handleForbiddenException.getStatus());
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiResponse<?>> handleConflictException(ConflictException conflictException) {
        ApiError handleConflictExcpetion = ApiError.builder()
                .status(HttpStatus.CONFLICT)
                .message(conflictException.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleConflictExcpetion), handleConflictExcpetion.getStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleAllException(Exception exception) {
        ApiError handleAllException = ApiError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .message(exception.getMessage())
                .build();

        return new ResponseEntity<>(new ApiResponse<>(handleAllException), handleAllException.getStatus());
    }
}
