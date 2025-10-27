package com.ecommerce.interfaces.http;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {

    @Mock
    private MessageSource messageSource;

    @InjectMocks
    private GlobalExceptionHandler globalExceptionHandler;

    @BeforeEach
    void setUp() {
        LocaleContextHolder.setLocale(Locale.ENGLISH);
    }

    @Test
    void shouldHandleIllegalArgumentException() {
        // Given
        String exceptionMessage = "Product not found";
        String errorType = "Business Logic Error";
        IllegalArgumentException exception = new IllegalArgumentException(exceptionMessage);
        
        when(messageSource.getMessage(eq("error.type.business.logic"), isNull(), any(Locale.class)))
                .thenReturn(errorType);

        // When
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response = 
                globalExceptionHandler.handleIllegalArgumentException(exception);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        
        GlobalExceptionHandler.ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.BAD_REQUEST.value(), errorResponse.getStatus());
        assertEquals(errorType, errorResponse.getError());
        assertEquals(exceptionMessage, errorResponse.getMessage());
        assertNotNull(errorResponse.getTimestamp());
        
        verify(messageSource).getMessage(eq("error.type.business.logic"), isNull(), any(Locale.class));
    }

    @Test
    void shouldHandleMethodArgumentNotValidException() {
        // Given
        MethodArgumentNotValidException exception = mock(MethodArgumentNotValidException.class);
        BindingResult bindingResult = mock(BindingResult.class);
        
        FieldError fieldError1 = new FieldError("product", "name", "Name cannot be empty");
        FieldError fieldError2 = new FieldError("product", "price", "Price must be positive");
        List<FieldError> fieldErrors = Arrays.asList(fieldError1, fieldError2);
        
        when(exception.getBindingResult()).thenReturn(bindingResult);
        when(bindingResult.getAllErrors()).thenReturn(Arrays.asList(fieldError1, fieldError2));
        
        String errorType = "Validation Failed";
        when(messageSource.getMessage(eq("error.type.validation.failed"), isNull(), any(Locale.class)))
                .thenReturn(errorType);

        // When
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response = 
                globalExceptionHandler.handleValidationExceptions(exception);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        
        GlobalExceptionHandler.ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.BAD_REQUEST.value(), errorResponse.getStatus());
        assertEquals(errorType, errorResponse.getError());
        assertEquals("Name cannot be empty, Price must be positive", errorResponse.getMessage());
        assertNotNull(errorResponse.getTimestamp());
        
        verify(messageSource).getMessage(eq("error.type.validation.failed"), isNull(), any(Locale.class));
    }

    @Test
    void shouldHandleHttpMediaTypeNotSupportedException() {
        // Given
        HttpMediaTypeNotSupportedException exception = mock(HttpMediaTypeNotSupportedException.class);
        String errorType = "Unsupported Media Type";
        String errorMessage = "Content type not supported";
        
        when(messageSource.getMessage(eq("error.type.unsupported.media.type"), isNull(), any(Locale.class)))
                .thenReturn(errorType);
        when(messageSource.getMessage(eq("error.message.unsupported.media.type"), isNull(), any(Locale.class)))
                .thenReturn(errorMessage);

        // When
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response = 
                globalExceptionHandler.handleHttpMediaTypeNotSupportedException(exception);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        
        GlobalExceptionHandler.ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.BAD_REQUEST.value(), errorResponse.getStatus());
        assertEquals(errorType, errorResponse.getError());
        assertEquals(errorMessage, errorResponse.getMessage());
        assertNotNull(errorResponse.getTimestamp());
        
        verify(messageSource).getMessage(eq("error.type.unsupported.media.type"), isNull(), any(Locale.class));
        verify(messageSource).getMessage(eq("error.message.unsupported.media.type"), isNull(), any(Locale.class));
    }

    @Test
    void shouldHandleGenericException() {
        // Given
        Exception exception = new RuntimeException("Unexpected error");
        String errorType = "Internal Server Error";
        String errorMessage = "An internal server error occurred";
        
        when(messageSource.getMessage(eq("error.type.internal.server"), isNull(), any(Locale.class)))
                .thenReturn(errorType);
        when(messageSource.getMessage(eq("error.message.internal.server"), isNull(), any(Locale.class)))
                .thenReturn(errorMessage);

        // When
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response = 
                globalExceptionHandler.handleGenericException(exception);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        
        GlobalExceptionHandler.ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), errorResponse.getStatus());
        assertEquals(errorType, errorResponse.getError());
        assertEquals(errorMessage, errorResponse.getMessage());
        assertNotNull(errorResponse.getTimestamp());
        
        verify(messageSource).getMessage(eq("error.type.internal.server"), isNull(), any(Locale.class));
        verify(messageSource).getMessage(eq("error.message.internal.server"), isNull(), any(Locale.class));
    }

    @Test
    void shouldCreateErrorResponseWithAllFields() {
        // Given
        LocalDateTime timestamp = LocalDateTime.now();
        int status = 400;
        String error = "Test Error";
        String message = "Test Message";

        // When
        GlobalExceptionHandler.ErrorResponse errorResponse = 
                new GlobalExceptionHandler.ErrorResponse(timestamp, status, error, message);

        // Then
        assertEquals(timestamp, errorResponse.getTimestamp());
        assertEquals(status, errorResponse.getStatus());
        assertEquals(error, errorResponse.getError());
        assertEquals(message, errorResponse.getMessage());
    }

    @Test
    void shouldSetErrorResponseFields() {
        // Given
        GlobalExceptionHandler.ErrorResponse errorResponse = 
                new GlobalExceptionHandler.ErrorResponse(LocalDateTime.now(), 400, "Initial Error", "Initial Message");
        
        LocalDateTime newTimestamp = LocalDateTime.now().plusMinutes(1);
        int newStatus = 500;
        String newError = "Updated Error";
        String newMessage = "Updated Message";

        // When
        errorResponse.setTimestamp(newTimestamp);
        errorResponse.setStatus(newStatus);
        errorResponse.setError(newError);
        errorResponse.setMessage(newMessage);

        // Then
        assertEquals(newTimestamp, errorResponse.getTimestamp());
        assertEquals(newStatus, errorResponse.getStatus());
        assertEquals(newError, errorResponse.getError());
        assertEquals(newMessage, errorResponse.getMessage());
    }

    @Test
    void shouldHandleValidationExceptionWithSingleError() {
        // Given
        MethodArgumentNotValidException exception = mock(MethodArgumentNotValidException.class);
        BindingResult bindingResult = mock(BindingResult.class);
        
        FieldError fieldError = new FieldError("product", "name", "Name is required");
        
        when(exception.getBindingResult()).thenReturn(bindingResult);
        when(bindingResult.getAllErrors()).thenReturn(Arrays.asList(fieldError));
        
        String errorType = "Validation Failed";
        when(messageSource.getMessage(eq("error.type.validation.failed"), isNull(), any(Locale.class)))
                .thenReturn(errorType);

        // When
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response = 
                globalExceptionHandler.handleValidationExceptions(exception);

        // Then
        assertNotNull(response);
        GlobalExceptionHandler.ErrorResponse errorResponse = response.getBody();
        assertNotNull(errorResponse);
        assertEquals("Name is required", errorResponse.getMessage());
    }
}