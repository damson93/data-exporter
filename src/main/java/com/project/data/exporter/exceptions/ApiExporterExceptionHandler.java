package com.project.data.exporter.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ApiExporterExceptionHandler {

    @ExceptionHandler(ExceededXlsxRowLimitException.class)
    public ResponseEntity<ErrorResponse> handleExceededXlsxRowLimitException(ExceededXlsxRowLimitException ex) {
        final var body = new ErrorResponse(ex.getErrorCode(), ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(GlobalException.class)
    public ResponseEntity<ErrorResponse> handleGlobalExceptions(GlobalException ex) {
        ErrorResponse error = new ErrorResponse(ex.getErrorCode(), ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
