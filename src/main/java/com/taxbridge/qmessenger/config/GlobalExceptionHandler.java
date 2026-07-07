package com.taxbridge.qmessenger.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonLocation;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleAllExceptions(Exception ex) {
        log.error("Unhandled exception:", ex);

        Throwable root = ex;
        while (root.getCause() != null) {
            root = root.getCause();
        }

        if (root instanceof JsonParseException) {
            JsonParseException jpEx = (JsonParseException) root;
            JsonLocation loc = jpEx.getLocation();
            log.error("JSON parse error at line {}, column {}", loc.getLineNr(), loc.getColumnNr());

            return ResponseEntity.badRequest()
                    .body("JSON parse error at line " + loc.getLineNr()
                            + ", column " + loc.getColumnNr()
                            + ": " + jpEx.getOriginalMessage());
        }

        return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
    }
}
