package com.project.data.exporter.exceptions;

public abstract class GlobalException extends RuntimeException {
    
    GlobalException(String message) {
        super(message);
    }

    public abstract String getErrorCode();
}