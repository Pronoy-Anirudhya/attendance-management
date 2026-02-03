package com.bracits.payrollmybrac.exception;

import com.bracits.payrollmybrac.utils.helper.ExceptionHandlerUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleAllExceptions(Exception ex) {
        return ExceptionHandlerUtil.handleException(
                "Internal server error occurred. Reason: " + ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR, ex);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> handleNotFoundException(NotFoundException ex) {
        return ExceptionHandlerUtil.handleException(ex.getMessage(), HttpStatus.NOT_FOUND, ex);
    }
}
