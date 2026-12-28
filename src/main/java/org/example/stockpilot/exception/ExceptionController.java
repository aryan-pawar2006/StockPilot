package org.example.stockpilot.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;


@RestControllerAdvice
public class ExceptionController {
    @ExceptionHandler(InvalidInputException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(InvalidInputException ex)
    {
      return build(HttpStatus.CONFLICT,ex.getMessage());
    }

    @ExceptionHandler(ItemDoesNotFound.class)
    public ResponseEntity<ErrorResponse> handleDoesNotFound(ItemDoesNotFound ex)
    {
        return build(HttpStatus.CONFLICT,ex.getMessage());
    }


    //for building the message :
    public ResponseEntity<ErrorResponse> build (HttpStatus status, String message)
    {
        ErrorResponse errorResponse=new ErrorResponse(LocalDateTime.now(), status.value(), message);
        return ResponseEntity.status(status).body(errorResponse);
    }
}
