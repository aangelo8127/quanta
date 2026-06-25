package com.quanta.mrp.infrastructure.exception;

import com.quanta.mrp.domain.exception.ExternalServiceException;
import com.quanta.mrp.domain.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Mono<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        return Mono.just(new ErrorResponse(ex.getMessage(), 404));
    }

    @ExceptionHandler(ExternalServiceException.class)
    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    public Mono<ErrorResponse> handleExternalServiceError(ExternalServiceException ex) {
        return Mono.just(new ErrorResponse(ex.getMessage(), 502));
    }
    
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Mono<ErrorResponse> handleGenericError(Exception ex) {
        ex.printStackTrace();
        return Mono.just(new ErrorResponse("Internal Server Error", 500));
    }
}

record ErrorResponse(String message, int status) {}
