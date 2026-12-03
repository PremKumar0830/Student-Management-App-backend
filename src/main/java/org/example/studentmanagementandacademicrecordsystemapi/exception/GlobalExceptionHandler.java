package org.example.studentmanagementandacademicrecordsystemapi.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.example.studentmanagementandacademicrecordsystemapi.dto.ExceptionResponseDto;
import org.example.studentmanagementandacademicrecordsystemapi.dto.ValidationExceptionResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ExceptionResponseDto> handleResourceNotFound(ResourceNotFound ex, HttpServletRequest request) {
        ExceptionResponseDto error = new ExceptionResponseDto(
                LocalDateTime.now(), ex.getMessage(), HttpStatus.NOT_FOUND.value(), "Not Found", request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(DuplicateResource.class)
    public ResponseEntity<ExceptionResponseDto> handleDuplicateResource(DuplicateResource ex, HttpServletRequest request) {
        ExceptionResponseDto error = new ExceptionResponseDto(
                LocalDateTime.now(), ex.getMessage(), HttpStatus.CONFLICT.value(), "Conflict", request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationExceptionResponseDto> handleValidationExceptions(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> fieldErrors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        }

        ValidationExceptionResponseDto validationError = new ValidationExceptionResponseDto(
                LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(), "Validation Failed", "Invalid input parameters", request.getRequestURI(), fieldErrors
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(validationError);
    }
}