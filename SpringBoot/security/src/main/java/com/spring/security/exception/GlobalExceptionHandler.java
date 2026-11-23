package com.spring.security.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

        // Handle IllegalArgumentException
        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<String> handleIllegalArgument(
                        IllegalArgumentException ex) {

                return new ResponseEntity<>(
                                ex.getMessage(),
                                HttpStatus.BAD_REQUEST);
        }

        // Handle validation errors
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<List<String>> handleValidation(
                        MethodArgumentNotValidException ex) {

                List<String> errors = ex.getBindingResult()
                                .getFieldErrors()
                                .stream()
                                .map(error -> error.getDefaultMessage())
                                .toList();

                return new ResponseEntity<>(
                                errors,
                                HttpStatus.BAD_REQUEST);
        }

        // DUPLICATE EMAIL
        @ExceptionHandler(DuplicateEmailException.class)
        public ResponseEntity<String> handlerDuplicateEmail(DuplicateEmailException ex) {

                return new ResponseEntity<>(
                                ex.getMessage(),
                                HttpStatus.CONFLICT);
        }

        // INVALID CREDENTIALS
        @ExceptionHandler(InvalidCredentialsException.class)
        public ResponseEntity<String> handleInvalidCredentials(
                        InvalidCredentialsException ex) {

                return new ResponseEntity<>(
                                ex.getMessage(),
                                HttpStatus.UNAUTHORIZED);
        }

        // Handle other exceptions
        @ExceptionHandler(Exception.class)
        public ResponseEntity<String> handleGlobalException(Exception ex) {

                return new ResponseEntity<>(
                                "Something went wrong",
                                HttpStatus.INTERNAL_SERVER_ERROR);
        }

}
