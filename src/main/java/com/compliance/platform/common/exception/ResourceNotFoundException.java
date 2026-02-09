package com.compliance.platform.common.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(String entityName, Object id) {
        super(
                String.format("%s not found with id: %s", entityName, id),
                "RESOURCE_NOT_FOUND",
                HttpStatus.NOT_FOUND);
    }

    public ResourceNotFoundException(String message) {
        super(message, "RESOURCE_NOT_FOUND", HttpStatus.NOT_FOUND);
    }
}
