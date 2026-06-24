package com.radian1001.projects.Lovable_clone.error;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;

import java.time.Instant;
import java.util.List;

public record ApiError(
        HttpStatus status,
        String message,
        Instant timestamp,

       //this is exclude this in case the errorField is null
       @JsonInclude(JsonInclude.Include.NON_NULL)
        List<ApiFieldError> fieldErrors
){
    public ApiError(HttpStatus status, String message) {
        this(status, message, Instant.now(), null);
    }

    public ApiError(HttpStatus status, String message,List<ApiFieldError> fieldErrors) {
        this(status, message, Instant.now(),fieldErrors);}

    public record ApiFieldError(
            String field,
            String message
    ){};
}

