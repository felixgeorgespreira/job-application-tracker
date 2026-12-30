package com.felix.job_application_tracker.exception;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException exception){
        Map<String, String> errors = new HashMap<>();

        // Spring throws MethodArgumentNotValidException when @Valid fails.
        // getBindingResult() gives the validation report, getFieldErrors() gives each invalid field,
        // and each FieldError gives us the field name and its validation message.
        for(FieldError fieldError : exception.getBindingResult().getFieldErrors()){
            String fieldName = fieldError.getField();
            String message = fieldError.getDefaultMessage();

            errors.put(fieldName, message);

        }
        return ResponseEntity.badRequest().body(errors);
    }

}
