package org.example.ex_04.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger=
            LoggerFactory.getLogger(
                    GlobalExceptionHandler.class
            );

    @ExceptionHandler(
            StudentNotFoundException.class
    )
    public ResponseEntity<?> handleStudentNotFound(
            StudentNotFoundException e
    ){

        Map<String,Object> response=
                new HashMap<>();

        response.put(
                "error",
                e.getMessage()
        );

        response.put(
                "status",
                404
        );

        return ResponseEntity
                .status(
                        HttpStatus.NOT_FOUND
                )
                .body(response);
    }


    @ExceptionHandler(
            Exception.class
    )
    public ResponseEntity<?> handleException(
            Exception e
    ){

        logger.error(
                "Unexpected error: {}",
                e.getMessage()
        );

        Map<String,Object> response=
                new HashMap<>();

        response.put(
                "error",
                "Internal server error"
        );

        response.put(
                "status",
                500
        );

        return ResponseEntity
                .status(
                        HttpStatus.INTERNAL_SERVER_ERROR
                )
                .body(response);
    }

}
