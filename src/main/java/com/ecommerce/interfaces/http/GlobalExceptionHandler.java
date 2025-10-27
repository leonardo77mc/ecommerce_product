package com.ecommerce.interfaces.http;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    public GlobalExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        String errorType = messageSource.getMessage("error.type.business.logic", 
                                                   null, 
                                                   LocaleContextHolder.getLocale());
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                errorType,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        StringBuilder message = new StringBuilder();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            if (message.length() > 0) {
                message.append(", ");
            }
            message.append(errorMessage);
        });

        String errorType = messageSource.getMessage("error.type.validation.failed", 
                                                   null, 
                                                   LocaleContextHolder.getLocale());
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                errorType,
                message.toString()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleHttpMediaTypeNotSupportedException(HttpMediaTypeNotSupportedException ex) {
        String errorType = messageSource.getMessage("error.type.unsupported.media.type", 
                                                   null, 
                                                   LocaleContextHolder.getLocale());
        String errorMessage = messageSource.getMessage("error.message.unsupported.media.type", 
                                                      null, 
                                                      LocaleContextHolder.getLocale());
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                errorType,
                errorMessage
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        String errorType = messageSource.getMessage("error.type.internal.server", 
                                                   null, 
                                                   LocaleContextHolder.getLocale());
        String errorMessage = messageSource.getMessage("error.message.internal.server", 
                                                      null, 
                                                      LocaleContextHolder.getLocale());
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                errorType,
                errorMessage
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @Schema(description = "#{messageSource.getMessage('schema.error.response.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
    public static class ErrorResponse {
        
        @Schema(description = "#{messageSource.getMessage('field.error.timestamp.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
                example = "#{messageSource.getMessage('example.error.timestamp', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
        private LocalDateTime timestamp;
        
        @Schema(description = "#{messageSource.getMessage('field.error.status.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
                example = "400")
        private int status;
        
        @Schema(description = "#{messageSource.getMessage('field.error.error.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
                example = "Validation Failed")
        private String error;
        
        @Schema(description = "#{messageSource.getMessage('field.error.message.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
                example = "#{messageSource.getMessage('example.error.message', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
        private String message;

        public ErrorResponse(LocalDateTime timestamp, int status, String error, String message) {
            this.timestamp = timestamp;
            this.status = status;
            this.error = error;
            this.message = message;
        }

        // Getters
        public LocalDateTime getTimestamp() { return timestamp; }
        public int getStatus() { return status; }
        public String getError() { return error; }
        public String getMessage() { return message; }

        // Setters
        public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
        public void setStatus(int status) { this.status = status; }
        public void setError(String error) { this.error = error; }
        public void setMessage(String message) { this.message = message; }
    }
}