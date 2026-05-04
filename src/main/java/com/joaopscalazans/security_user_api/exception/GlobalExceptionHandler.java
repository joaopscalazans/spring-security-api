package com.joaopscalazans.security_user_api.exception;

import com.joaopscalazans.security_user_api.dto.ExceptionDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    private final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ExceptionDTO> handleUserAlreadyExists(BusinessException e, HttpServletRequest request) {
        return createResponse(
                HttpStatus.BAD_REQUEST,
                "BAD_REQUEST",
                e.getMessage(),
                request
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionDTO> handleException(Exception e, HttpServletRequest request) {

        this.log.error("Unexpected error at"+request.getRequestURI(),e);

        return createResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "INTERNAL_SERVER_ERROR",
                "Internal Server Error",
                request
        );
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ExceptionDTO> handleUsernameNotFoundException(UsernameNotFoundException e, HttpServletRequest request) {
        return createResponse(
                HttpStatus.NOT_FOUND,
                "NOT_FOUND",
                e.getMessage(),
                request
        );
    }


    private ResponseEntity<ExceptionDTO> createResponse(HttpStatus status, String error, String message, HttpServletRequest request) {
        ExceptionDTO dto = new ExceptionDTO(
                LocalDateTime.now(),
                status.value(),
                error,
                message,
                request.getRequestURI()
        );

        return new ResponseEntity<>(dto, status);
    }
}
