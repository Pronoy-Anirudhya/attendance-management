package com.bracits.payrollmybrac.utils.helper;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.PrintWriter;
import java.io.StringWriter;

@Slf4j
public class ExceptionHandlerUtil {
    private ExceptionHandlerUtil() {}

    public static ResponseEntity<?> handleException(String errorMessage, HttpStatus httpStatus, Exception ex) {
        log.error(errorMessage, ex);
        return ApiResponseUtil.failureWithHttpStatus(errorMessage, httpStatus);
    }

    public static String getStackTraceAsString(Throwable throwable) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        throwable.printStackTrace(pw);
        return sw.toString();
    }
}
