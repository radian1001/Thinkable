package com.radian1001.projects.Lovable_clone.error;

import lombok.Data;

@Data
public class ResourceNotFoundException extends RuntimeException {
    private final String resourceName;
    private final String resourceId;

    public ResourceNotFoundException(String message, String resourceName, String resourceId) {
        super(message);
        this.resourceName = resourceName;
        this.resourceId = resourceId;
    }
}
