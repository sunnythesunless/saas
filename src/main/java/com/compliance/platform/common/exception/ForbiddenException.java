package com.compliance.platform.common.exception;

import org.springframework.http.HttpStatus;

public class ForbiddenException extends BusinessException {
    
    public ForbiddenException(String message) {
        super(message, "FORBIDDEN", HttpStatus.FORBIDDEN);
    }

    public ForbiddenException() {
        this("Access denied");
    }
}
