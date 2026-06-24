package com.radian1001.projects.Lovable_clone.error;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionalHandler {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError>handleBadRequestException(BadRequestException ex){
        ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST,ex.getMessage());
        log.error("BadRequestException: {}",ex.getMessage(),ex);
        return ResponseEntity.status(apiError.status()).body(apiError);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError>handleResourceNotFoundException(ResourceNotFoundException ex){
        ApiError apiError = new ApiError(HttpStatus.NOT_FOUND,ex.getResourceName()+" with id "+ex.getResourceId()+" not found");
        log.error("ResourceNotFoundException: {}",ex.getMessage(),ex);
        return ResponseEntity.status(apiError.status()).body(apiError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError>handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
        List<ApiError.ApiFieldError> fieldErrorList=ex.getBindingResult().getFieldErrors().stream().map(
                error->new ApiError.ApiFieldError(error.getField(),error.getDefaultMessage())
        ).toList();
        ApiError apiError= new ApiError(HttpStatus.BAD_REQUEST,"Input validation failed",fieldErrorList);
        log.error("MethodArgumentNotValidException: {}",ex.getMessage(),ex);
        return ResponseEntity.status(apiError.status()).body(apiError);
    }

}
