package com.example.studentportal.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // ──────────────────────────────────────────────────────────────────────────
    //  404 NOT FOUND — Student doesn't exist
    // ──────────────────────────────────────────────────────────────────────────
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(StudentNotFoundException ex) {
        log.warn("StudentNotFoundException: {}", ex.getMessage());
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  409 CONFLICT — Duplicate roll number
    // ──────────────────────────────────────────────────────────────────────────
    @ExceptionHandler(DuplicateRollException.class)
    public ResponseEntity<Map<String, Object>> handleDuplicate(DuplicateRollException ex) {
        log.warn("DuplicateRollException: {}", ex.getMessage());
        return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage());
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  400 BAD REQUEST — @Valid annotation failures (blank name, invalid year, etc.)
    // ──────────────────────────────────────────────────────────────────────────
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(
            MethodArgumentNotValidException ex) {

        // Extract the first validation error message
        String errorMessage = ex.getBindingResult()
                .getAllErrors()
                .get(0)
                .getDefaultMessage();

        log.warn("Validation error: {}", errorMessage);
        return buildErrorResponse(HttpStatus.BAD_REQUEST, errorMessage);
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  500 INTERNAL SERVER ERROR — Unexpected errors (catch-all)
    // ──────────────────────────────────────────────────────────────────────────
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneral(Exception ex) {
        log.error("Unexpected error: {}", ex.getMessage(), ex);
        return buildErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "An unexpected error occurred. Please try again."
        );
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  HELPER — Builds a clean JSON error response body
    // ──────────────────────────────────────────────────────────────────────────
    private ResponseEntity<Map<String, Object>> buildErrorResponse(
            HttpStatus status, String message) {

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now().toString());
        body.put("status",    status.value());
        body.put("error",     status.getReasonPhrase());
        body.put("message",   message);

        return new ResponseEntity<>(body, status);
    }
}
