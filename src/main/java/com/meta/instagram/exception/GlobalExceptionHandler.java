package com.meta.instagram.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);//for seeing messages in terminal

    @ExceptionHandler(UserException.class)
    public ResponseEntity<ErrorDetails> handleUserException
            (UserException ex, WebRequest req){
        logger.warn("UserException: {}",ex.getMessage());
        ErrorDetails error = new ErrorDetails(
                ex.getMessage(),
                req.getDescription(false),
                LocalDateTime.now()
        );

        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleOtherExceptions(
            Exception ex, WebRequest req
    ){
        logger.warn("[ERROR] : ",ex);
        ErrorDetails error = new ErrorDetails(
                ex.getMessage(),
                req.getDescription(false),
                LocalDateTime.now()
        );

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
