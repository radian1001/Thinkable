package com.radian1001.projects.Lovable_clone.error;

import org.springframework.http.HttpStatus;

import java.time.Instant;

public record ApiError(
        HttpStatus status,
        String message,
        Instant timestamp
){
    public ApiError(HttpStatus status, String message) {
        this(status, message, Instant.now());
    }


}
