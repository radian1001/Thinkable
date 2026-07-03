package com.radian1001.projects.Lovable_clone.error;


import lombok.Data;
import lombok.Getter;

@Data
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
