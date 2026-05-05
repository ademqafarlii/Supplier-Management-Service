package com.example.suppliermanagementservice.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private String getPath(WebRequest webRequest) {
        return webRequest.getDescription(false).replace("uri=", "");
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentialsException(BadCredentialsException e, WebRequest webRequest) {
        log.error("Bad credentials exception", e);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                ErrorResponse.builder()
                        .message(Map.of("message", "Invalid email or password."))
                        .path(getPath(webRequest))
                        .statusCode(HttpStatus.UNAUTHORIZED.value())
                        .timestamp(LocalDate.now())
                        .build()
        );
    }

    @ExceptionHandler(InternalAuthenticationServiceException.class)
    public ResponseEntity<ErrorResponse> handleInternalAuthenticationServiceException(InternalAuthenticationServiceException e, WebRequest webRequest) {
        log.error("Internal authentication exception", e);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                ErrorResponse.builder()
                        .message(Map.of("message", e.getMessage()))
                        .path(getPath(webRequest))
                        .statusCode(HttpStatus.UNAUTHORIZED.value())
                        .timestamp(LocalDate.now())
                        .build()
        );
    }

    @ExceptionHandler(EmailAlreadyInUseException.class)
    public ResponseEntity<ErrorResponse> handleEmailAlreadyInUseException(EmailAlreadyInUseException e, WebRequest webRequest) {
        log.error("Email already in use exception", e);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ErrorResponse.builder()
                        .message(Map.of("message", e.getMessage()))
                        .path(getPath(webRequest))
                        .statusCode(HttpStatus.BAD_REQUEST.value())
                        .timestamp(LocalDate.now())
                        .build()
        );
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleInvalidCredentials(InvalidCredentialsException e, WebRequest webRequest) {
        log.error("Invalid credentials exception", e);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                ErrorResponse.builder()
                        .message(Map.of("message", e.getMessage()))
                        .path(getPath(webRequest))
                        .statusCode(HttpStatus.UNAUTHORIZED.value())
                        .timestamp(LocalDate.now())
                        .build()
        );
    }

    @ExceptionHandler(SupplierNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleSupplierNotFoundException(SupplierNotFoundException e, WebRequest webRequest) {
        log.error("Supplier not found exception", e);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                ErrorResponse.builder()
                        .message(Map.of("message", e.getMessage()))
                        .path(getPath(webRequest))
                        .statusCode(HttpStatus.NOT_FOUND.value())
                        .timestamp(LocalDate.now())
                        .build()
        );
    }

    @ExceptionHandler(AuthorizationException.class)
    public ResponseEntity<ErrorResponse> handleAuthorizationException(AuthorizationException e, WebRequest webRequest) {
        log.error("Authorization token not found", e);
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
                ErrorResponse.builder()
                        .message(Map.of("message", e.getMessage()))
                        .path(getPath(webRequest))
                        .statusCode(HttpStatus.FORBIDDEN.value())
                        .timestamp(LocalDate.now())
                        .build()
        );
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorResponse> handleNoSuchElementException(NoSuchElementException e, WebRequest webRequest) {
        log.error("No such element exception", e);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ErrorResponse.builder()
                        .message(Map.of("message", e.getMessage()))
                        .path(getPath(webRequest))
                        .statusCode(HttpStatus.BAD_REQUEST.value())
                        .timestamp(LocalDate.now())
                        .build()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException e, WebRequest webRequest) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(fieldError ->
                errors.put(fieldError.getField(), fieldError.getDefaultMessage()));
        log.error("Field is not valid : {}", errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ErrorResponse.builder()
                        .message(errors)
                        .path(getPath(webRequest))
                        .statusCode(HttpStatus.BAD_REQUEST.value())
                        .timestamp(LocalDate.now())
                        .build()
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception e, WebRequest webRequest) {
        log.error("Unexpected exception", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                ErrorResponse.builder()
                        .message(Map.of("message", e.getMessage()))
                        .path(getPath(webRequest))
                        .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                        .timestamp(LocalDate.now())
                        .build()
        );
    }
}