package com.example.themagicwand.exceptions;

import com.example.themagicwand.domain.dto.response.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.time.LocalDate;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handlerResourceNotFound(EntityNotFoundException e){
        return buildErrorResponse(HttpStatus.NOT_FOUND, e.getMessage());
    }
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ApiErrorResponse> handlerBadRequest(ValidationException e){
        return buildErrorResponse(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<ApiErrorResponse> handlerBadRequest(BusinessRuleException e){
        return buildErrorResponse(HttpStatus.UNPROCESSABLE_CONTENT, e.getMessage());
    }

    @ExceptionHandler(ConflictsException.class)
    public ResponseEntity<ApiErrorResponse> handlerBadRequest(ConflictsException e){
        return buildErrorResponse(HttpStatus.CONFLICT, e.getMessage());
    }

    public ResponseEntity<ApiErrorResponse> buildErrorResponse(HttpStatus status, Object message){
        String uri = ServletUriComponentsBuilder.fromCurrentRequestUri().build().getPath();
        return  ResponseEntity
                .status(status)
                .body(ApiErrorResponse.builder()
                        .uri(uri)
                        .message(message)
                        .status(status.value())
                        .time(LocalDate.now())
                        .build());
    }
}
