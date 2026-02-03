package com.bracits.payrollmybrac.utils.helper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LoggerUtil {
    private LoggerUtil() {
    }

    public static void logInfo(String template, Object... args) {
        if (log.isInfoEnabled()) {
            log.info(template, args);
        }
    }

    public static void logError(String template, Object... args) {
        if (log.isErrorEnabled()) {
            log.error(template, args);
        }
    }

    public static void logDebug(String template, Object... args) {
        if (log.isDebugEnabled()) {
            log.debug(template, args);
        }
    }
}