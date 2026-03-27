// Package declaration for exception handling
package com.app.dealer_vehicle.exception.ExceptionsAdvice;

// Importing required Spring Framework classes


import com.app.dealer_vehicle.exception.AuthenticationException;
import com.app.dealer_vehicle.exception.DuplicateResourceException;
import com.app.dealer_vehicle.exception.ResourceNotFoundException;
import com.app.dealer_vehicle.response.ApiResponse;
import jakarta.persistence.OptimisticLockException;
import org.springframework.dao.DataIntegrityViolationException;

import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

import java.util.stream.Collectors;


// Global exception handler for the application
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse> handleAuthenticationException(AuthenticationException ex) {
        HttpStatus status = HttpStatus.UNAUTHORIZED;
        return buildResponsibility(ex, status);

    }



    // TODO ... build the cruds to support the versioning on add, update (just to learn how to do it ... when is another story)

    @ExceptionHandler(OptimisticLockException.class)
    public ResponseEntity<?> handleOptimisticLockException(OptimisticLockException ex) {

        HttpStatus status = HttpStatus.CONFLICT;
        return buildResponsibility(ex, "Record was updated by another user. Please refresh the page.", status);

    }


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> handleResourceNotFoundException(ResourceNotFoundException ex) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        return buildResponsibility(ex, status);
    }


    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiResponse> handleResponseStatusException(ResponseStatusException ex) {
        return buildResponsibility(ex, HttpStatus.valueOf(ex.getStatusCode().value()));
    }


    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ApiResponse> handleDuplicateResourceException(DuplicateResourceException ex) {
        return buildResponsibility(ex, HttpStatus.BAD_REQUEST);
    }


    // field validations handler
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleValidationException(MethodArgumentNotValidException ex) {
        String errorMessage = null;
        errorMessage = ex.getBindingResult().getFieldErrors().stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .collect(Collectors.joining(", "));
        return ResponseEntity.badRequest().body(new ApiResponse(HttpStatus.BAD_REQUEST, errorMessage, null));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse> handleBadJson(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest()
                .body(new ApiResponse(HttpStatus.BAD_REQUEST, "Invalid JSON format or data type", ex.getMessage()));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        return ResponseEntity.badRequest()
                .body(new ApiResponse(HttpStatus.BAD_REQUEST, "Database constraint violation", null));
    }

    // Generic exception handler (catch-all)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleGeneralExceptions(Exception ex) {
        // Default to BAD_REQUEST status for unhandled exceptions
        return buildResponsibility(ex, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Helper method to build consistent error responses
    private ResponseEntity<ApiResponse> buildResponsibility(Exception ex, HttpStatus status) {
        return buildResponsibility(ex, ex.getMessage(), status);
    }

    // if you want to put optional messages
    private ResponseEntity<ApiResponse> buildResponsibility(Exception ex, String message, HttpStatus status) {
        ApiResponse error = new ApiResponse(status, message, null);
        return ResponseEntity.status(status).body(error);
    }


}